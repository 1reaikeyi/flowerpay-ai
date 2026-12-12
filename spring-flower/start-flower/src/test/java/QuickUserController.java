import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.StringRedisTemplate;
import start.FlowerApplication;

import java.util.concurrent.TimeUnit;

@SpringBootTest(classes = FlowerApplication.class)
public class QuickUserController {

    @Autowired
    private StringRedisTemplate stringRedisTemplate;

    @Test
    public void testRedisConnect() {
        String key = "test:connect";
        String value = "ok-" + System.currentTimeMillis();

        // 写入（带过期，避免残留）
        stringRedisTemplate.opsForValue().set(key, value, 60, TimeUnit.SECONDS);

        // 读取并比对
        String got = stringRedisTemplate.opsForValue().get(key);
        System.out.println("[Redis] write/read OK, key=" + key + ", value=" + got);
        Assertions.assertEquals(value, got, "Redis 读取值与写入值不一致");

        // 清理
        stringRedisTemplate.delete(key);
        System.out.println("[Redis] delete OK, key=" + key);
    }
}
