# 接入AI模块

**第一：首先确认用户需求**

用户需要创建和管理 AI 会话，通过连续对话咨询鲜花的用途、寓意和适合赠送的对象，并获得符合需求的鲜花或花束推荐。

用户还需要上传鲜花图片并输入问题，由系统识别图片内容，结合商品数据返回识别结果和匹配商品。

系统需要支持知识库文档入库、相似内容召回、上下文记忆和流式回答。

**第二：确认关键问题**

1）会话与消息如何关联：会话保存标题和用户等基础信息，消息保存具体对话内容，一个会话对应多条消息。

2）如何保留上下文记忆：根据会话生成 conversationId，在模型调用时加载对应会话的历史消息。

3）如何控制 RAG 回答质量：文档需要完成读取、向量化和入库；提问时按照相似度阈值和 TopK 召回内容，未命中时返回明确提示。

4）图片识别如何编排：需要完成文件校验、敏感词检测、图像识别、业务工具查询和全局状态汇总，并控制各节点的执行时间。

5）流式输出如何处理异常：需要支持停止生成、保存已输出内容、清理输出状态，并在模型调用异常时返回可理解的错误信息。

**第三：梳理业务流程**

拍一拍识别推荐花束，spring alibaba graph 编排流程图：

```mermaid
%%{init: {'theme':'neutral','themeVariables':{'fontSize':'8px','nodeBorder':'2px'},'flowchart':{'nodeSpacing':8,'rankSpacing':32,'useMaxWidth':false,'curve':'basis'}}}%%
flowchart TD
    Start(("上传图片 + 文字提问"))
    C["ImgComperhendController"]

    subgraph CHAIN ["图片识别过程"]
        direction TB
        S1["1. 文件前置校验图片最大尺寸 2048×2048限制文件格式<br/>
        	2. SensitiveWordInterceptor 拦截检测提问文本敏感词 →命中直接返回 400 拦截<br/>
        	3. 文件统一转 Base64 编码(上传 byte[] 转换base64)"]
        
        subgraph GRAPH ["StateGraph 工作流 (异步节点)"]
            direction TB
  
            subgraph VGROUP ["node1 · VisualNode (异步+流式持续输出，最长10s)"]
                direction TB
                V1["① 读取 Base64 图像<br/>
                	② 封装 Image Media 多模态对象<br/>
                	③ 调用独立 visualChatClient 识别图像内容<br/>
                	④ 识别文本 → visualResult 写入 state"]
            end
            
            visualResult["visualResult"]
            
            subgraph TGROUP ["node2 · ToolNode (异步+流式持续输出，最长30s)"]
                direction TB
                INPUT1["1.读取 state.visualResult<br/>
                2.获取 question,prompt 拼接模糊查询<br/>
                3.根据 prompt 模板拼接执行<br/>
                4.调用业务@Tool工具查询 → toolResult 写入 state"]
                end
            
            toolResult["toolResult"]
            ST[("全局 State{visualResult, toolResult}")]
            
            %% 节点间数据流连接
            VGROUP --> visualResult
            visualResult --> TGROUP
            visualResult --> ST
            TGROUP --> toolResult
            toolResult --> ST
        end

        S5["5. 收集 graph 全部 state 数据<br/>(识别结果 + 匹配商品) 一起返回"]
    end

    End(("前端接收统一响应"))

    %% 主流程串联
    Start --> C --> S1
    S1 --> VGROUP
    ST --> S5 --> End
```

问一问 RAG 的使用用途、送人对象：

```mermaid
%%{init: {'theme':'neutral','themeVariables':{'fontSize':'8px','nodeBorder':'2px'},'flowchart':{'nodeSpacing':8,'rankSpacing':32,'useMaxWidth':false,'curve':'basis'}}}%%
flowchart TD
    subgraph 内部文档入库Ingestion
        D[原始文档<br/>PDF/MD/TXT]
        D --> DR[DocumentReader 文档读取]
        DR --> EM1[EmbeddingModel 向量化]
        EM1 --> VS[VectorStore 向量库<br/>存储向量+文本块]
    end

    subgraph 在线问答Runtime
        U[用户提问]
        U --> CC[ChatClient]
        CC --> QA[QuestionAnswerAdvisor 拦截]
        QA -->  EM2[EmbeddingModel 问题向量化]
        EM2 --> VS
        VS --> R[召回TopK相关Chunk]
        R --> P[Prompt组装系统提示+上下文+用户问题]
        P --> LLM[ChatModel 大模型]
        LLM --> A[返回答案]
    end
```

**第四：数据建模**

| 数据模型 | 用途 | 主要字段或结构 |
| -------- | ---- | -------------- |
| chat_session | 存储会话维度信息，以 session_id 业务 ID 标识会话 | id、sessionId、userId、title、createTime、updateTime |
| chat_record | 存储具体对话消息，通过 sessionId 关联会话，并为上下文记忆提供数据 | id、sessionId、data、createTime、updateTime |
| VectorStore 文档 | 保存知识库文本块、向量及元数据，用于相似度检索 | 固定文档 ID、文本内容、向量、元数据、相似度分数 |
| Graph State | 在图片识别工作流节点之间传递数据 | visualResult、toolResult |

chat_session : chat_record = 1:N。模型调用使用由会话生成的 conversationId 加载对应历史消息。

**第五：编写需求规格说明书**

AI 问答与花束推荐需求用例如下：

| 项目         | AI 问答与花束推荐                                            |
| ------------ | ------------------------------------------------------------ |
| 功能名称     | 问一问 RAG 问答与拍一拍图片识别推荐                          |
| 功能描述     | 用户通过文字咨询鲜花用途和赠送对象，或上传图片并提问，系统结合知识库、视觉模型和商品工具返回答案及推荐花束 |
| 参与者       | 用户、ChatModel、视觉模型、VectorStore、商品查询工具         |
| 前置条件     | 用户已创建有效会话；知识库文档已完成向量入库；文字问答已配置 ChatModel；图片识别已配置视觉模型和商品工具 |
| 基本事件流程 | 1、用户创建或选择会话 2、用户输入问题或上传图片 3、系统校验输入并执行敏感词检测 4、文字问题执行向量检索并组装提示词，图片输入执行视觉识别和商品工具查询 5、模型生成回答 6、系统以流式事件返回内容 7、保存会话及对话记录 |
| 可选事件流程 | RAG 未命中：返回知识库未找到相关信息的提示；图片格式或尺寸不合法：拒绝处理并提示原因；命中敏感词：返回拦截结果；用户停止生成：保存已输出内容并结束流；模型或工具异常：返回生成失败提示并清理输出状态 |
| 数据描述     | 会话 ID、用户 ID、会话标题、用户问题、图片、召回文档、视觉识别结果、商品查询结果、模型输出事件 |
| 后置条件     | 返回 AI 回答或花束推荐结果，并保存相应会话和对话记录；结束或中断后清理输出状态 |
| 补充说明     | 拍一拍工作流返回识别结果与匹配商品；问一问返回数据事件和停止事件，前端根据事件类型处理展示 |
