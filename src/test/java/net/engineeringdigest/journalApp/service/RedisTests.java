package net.engineeringdigest.journalApp.service;


import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootTest
public class RedisTests {

    @Autowired
    private RedisTemplate redisTemplate;

    @Disabled
    @Test
    public void testSendEmail() {
        // You can replace these values with actual test values
        redisTemplate.opsForValue().set("email","gmail@gmail.com");
        Object salary = redisTemplate.opsForValue().get("salary");
        System.out.println(salary);

    }
}
