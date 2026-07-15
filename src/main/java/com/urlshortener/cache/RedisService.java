package com.urlshortener.cache;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class RedisService {

    private final StringRedisTemplate redisTemplate;

    public void save(String code, String url) {
        redisTemplate.opsForValue()
                .set(code, url, Duration.ofHours(24));
    }

    public String get(String code) {
        return redisTemplate.opsForValue().get(code);
    }

    public boolean exists(String code) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(code));
    }

}