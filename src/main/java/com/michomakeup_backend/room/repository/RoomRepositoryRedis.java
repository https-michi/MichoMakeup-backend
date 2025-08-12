package com.michomakeup_backend.room.repository;

import com.michomakeup_backend.room.model.Room;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository
public class RoomRepositoryRedis {

    private final RedisTemplate<String, Room> redisTemplate;
    private static final Duration TTL = Duration.ofHours(1);

    public RoomRepositoryRedis(RedisTemplate<String, Room> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void save(Room room) {
        redisTemplate.opsForValue().set(room.getId(), room, TTL);
        redisTemplate.opsForValue().set("room:code:" + room.getCode(), room, TTL);
    }

    public Room findByCode(String code) {
        return redisTemplate.opsForValue().get("room:code:" + code);
    }

}

