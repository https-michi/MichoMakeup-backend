package com.michomakeup_backend.games.fast_drawing.repository;

import com.michomakeup_backend.games.fast_drawing.dto.GameResponse;
import com.michomakeup_backend.games.fast_drawing.model.GameSession;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.time.Duration;
import java.util.*;

@Repository
public class GameRepositoryRedis {

    private final RedisTemplate<String, GameSession> redisTemplate;
    private final RedisTemplate<String, String> drawingRedisTemplate;
    private final RedisTemplate<String, GameResponse> gameResponseRedisTemplate;

    private static final Duration TTL = Duration.ofHours(1);
    private static final Duration TTL_DRAWING = Duration.ofHours(1);
    private static final Duration TTL_RESPONSE = Duration.ofHours(1);
    private static final Duration TTL_META = Duration.ofHours(1);

    public GameRepositoryRedis(RedisTemplate<String, GameSession> redisTemplate,
                               RedisTemplate<String, String> drawingRedisTemplate,
                               RedisTemplate<String, GameResponse> gameResponseRedisTemplate) {
        this.redisTemplate = redisTemplate;
        this.drawingRedisTemplate = drawingRedisTemplate;
        this.gameResponseRedisTemplate = gameResponseRedisTemplate;
    }

    public void save(GameSession session) {
        redisTemplate.opsForValue().set("game:" + session.getRoomCode(), session, TTL);
    }

    public void saveDrawing(String roomCode, String username, String drawingBase64) {
        String key = "drawing:" + roomCode + ":" + username;
        drawingRedisTemplate.opsForValue().set(key, drawingBase64, TTL_DRAWING);
    }

    public GameSession findByRoomCode(String roomCode) {
        return redisTemplate.opsForValue().get("game:" + roomCode);
    }

    public Map<String, String> getAllDrawingsFromRoom(String roomCode) {
        Map<String, String> drawings = new HashMap<>();
        Set<String> keys = drawingRedisTemplate.keys("drawing:" + roomCode + ":*");
        if (keys != null) {
            for (String key : keys) {
                String username = key.substring(("drawing:" + roomCode + ":").length());
                String drawingData = drawingRedisTemplate.opsForValue().get(key);
                if (drawingData != null) {
                    drawings.put(username, drawingData);
                }
            }
        }
        return drawings;
    }

    public void saveResponse(String roomCode, String username, GameResponse response) {
        String key = "response:" + roomCode + ":" + username;
        gameResponseRedisTemplate.opsForValue().set(key, response, TTL_RESPONSE);
    }

    public String getDrawing(String roomCode, String username) {
        String key = "drawing:" + roomCode + ":" + username;
        return drawingRedisTemplate.opsForValue().get(key);
    }

    public List<GameResponse> getAllResponsesFromRoom(String roomCode) {
        List<GameResponse> responses = new ArrayList<>();
        Set<String> keys = gameResponseRedisTemplate.keys("response:" + roomCode + ":*");
        if (keys != null) {
            for (String key : keys) {
                GameResponse response = gameResponseRedisTemplate.opsForValue().get(key);
                if (response != null) {
                    responses.add(response);
                }
            }
        }
        return responses;
    }
    public void saveDrawingMeta(String roomCode, String username, GameResponse drawingInfo) {
        String key = "drawing-meta:" + roomCode + ":" + username;
        gameResponseRedisTemplate.opsForValue().set(key, drawingInfo, TTL_META);
    }

    public GameResponse getDrawingMeta(String roomCode, String username) {
        String key = "drawing-meta:" + roomCode + ":" + username;
        return gameResponseRedisTemplate.opsForValue().get(key);
    }

}
