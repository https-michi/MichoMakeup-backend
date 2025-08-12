package com.michomakeup_backend.user.repository;

import com.michomakeup_backend.user.model.User;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository
public class UserRedisRepository {

    private final RedisTemplate<String, User> redisTemplate;
    private static final Duration TTL = Duration.ofHours(1);

    public UserRedisRepository(RedisTemplate<String, User> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void save(User user) {
        redisTemplate.opsForValue().set(user.getId(), user, TTL);
    }

    public User findById(String id) {
        return redisTemplate.opsForValue().get(id);
    }
}