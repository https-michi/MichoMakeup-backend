package com.michomakeup_backend.games.collaborative_drawing.repository;

import com.michomakeup_backend.games.collaborative_drawing.model.CollaborativeDrawingSession;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;

@Repository
public class CollaborativeDrawingRepository {

    private final RedisTemplate<String, CollaborativeDrawingSession> redisTemplate;
    private static final String PREFIX = "collab-session:";
    private static final Duration TTL_DRAWING = Duration.ofHours(1);

    public CollaborativeDrawingRepository(RedisTemplate<String, CollaborativeDrawingSession> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public void saveSession(CollaborativeDrawingSession session) {
        redisTemplate.opsForValue().set(PREFIX + session.getRoomCode(), session, TTL_DRAWING);
    }

    public CollaborativeDrawingSession getSession(String roomCode) {
        return redisTemplate.opsForValue().get(PREFIX + roomCode);
    }

    public void deleteSession(String roomCode) {
        redisTemplate.delete(PREFIX + roomCode);
    }
}
