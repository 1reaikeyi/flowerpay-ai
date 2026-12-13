package com.branch.service.tool;

import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.branch.model.enums.ChatEventTypeEnum;
import com.branch.model.vo.ChatEventVO;
import com.branch.service.memory.postgre.ChatRecordService;
import com.branch.service.session.SessionService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.Map;

@Service
@Slf4j
public class ToolServiceImpl implements ToolService {
    @Resource(name = "toolClient")
    private ChatClient chatClient;
    @Autowired
    private SessionService sessionService;
    @Autowired
    private ChatRecordService chatRecordService;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    private final static String  OUTPUT_STATUS = "OUTPUT_STATUS";
    // 输出结束的标记
    private static final ChatEventVO STOP_EVENT = ChatEventVO.builder()
            .eventType(ChatEventTypeEnum.STOP.getValue())
            .build();

    @Override
    public Flux<ChatEventVO> chat(String visualValue, String question, String sessionId) {

        PromptTemplate promptTemplate = new PromptTemplate(
                        "你是一个花店查询家。根据用户描述{input}，" +
                        "自行选择信息作为查询条件，进行解决用户的问题 {question}。");
        String prompt = promptTemplate.render(
                Map.of("input", visualValue, "question", question)
        );

        // 生成请求id
        var requestId = IdUtil.fastSimpleUUID();
        //控制是否stop
        var outputHash = stringRedisTemplate.boundHashOps(OUTPUT_STATUS);
        return chatClient.prompt()
                .user(prompt)
                .stream()
                .chatResponse()
                // 第一次输出内容时执行
                .doFirst(() -> outputHash.put(sessionId, "true"))  // 将布尔值转换为字符串存入 Redis
                .doFinally(signal -> outputHash.delete(sessionId))
                //控制是否继续
                .takeWhile(chatResponse -> outputHash.get(sessionId) != null)
                .filter(chatResponse -> chatResponse != null
                        && chatResponse.getResult() != null
                        && chatResponse.getResult().getOutput() != null
                        && chatResponse.getResult().getOutput().getText() != null)
                .map(chatResponse -> {
                    var finishReason = chatResponse.getResult().getMetadata().getFinishReason();
                    if (StrUtil.equals("STOP", finishReason)) {
                        var messageId = chatResponse.getMetadata().getId();
                        ToolResultHolder.put(messageId, "requestId", requestId);
                    }
                    String response = chatResponse.getResult().getOutput().getText();
                    ChatEventVO chatEventVO = ChatEventVO.builder()
                            .eventData(response)
                            .eventType(ChatEventTypeEnum.DATA.getValue())
                            .build();
                    return chatEventVO;
                })
                .concatWith(Flux.defer(() -> {
                    var map = ToolResultHolder.get(requestId);
                    if (CollectionUtil.isEmpty(map)) {
                        return Flux.just(STOP_EVENT);
                    }
                    ToolResultHolder.remove(requestId); // 清除参数列表
                    // 响应给前端的参数数据
                    return Flux.just(new ChatEventVO(map,ChatEventTypeEnum.PARAM.getValue()), STOP_EVENT);
                }));
    }

    /**
     * 停止生成
     *
     * @param sessionId 会话id
     */
    public void stop(String sessionId) {
        var outputHash = stringRedisTemplate.boundHashOps(OUTPUT_STATUS);
        // 移除标记
        outputHash.delete(sessionId);
    }

}
