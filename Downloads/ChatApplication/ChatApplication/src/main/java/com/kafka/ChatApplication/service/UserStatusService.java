package com.kafka.ChatApplication.service;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
@RequiredArgsConstructor
public class UserStatusService {

    private final RedisTemplate<String, String> redisTemplate;

    public void setOnline(String username) {
        redisTemplate.opsForValue().set(username, "ONLINE", 5, TimeUnit.MINUTES);
    }

    public void setOffline(String username) {
        redisTemplate.delete(username);
    }

    public String getStatus(String username) {
        return redisTemplate.opsForValue().get(username);
    }
}
