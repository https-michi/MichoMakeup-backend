package com.michomakeup_backend.games.collaborative_drawing.service;

import com.michomakeup_backend.games.collaborative_drawing.dto.DrawingEventDTO;
import com.michomakeup_backend.games.collaborative_drawing.dto.GameStartRequest;
import com.michomakeup_backend.games.collaborative_drawing.model.CollaborativeDrawingSession;
import com.michomakeup_backend.games.collaborative_drawing.repository.CollaborativeDrawingRepository;
import com.michomakeup_backend.room.model.Room;
import com.michomakeup_backend.user.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CollaborativeDrawingService {

    private final CollaborativeDrawingRepository repository;
    private final RedisTemplate<String, Room> roomRedisTemplate;
    private final SimpMessagingTemplate messagingTemplate;


    public CollaborativeDrawingSession startSession(GameStartRequest request) {
        CollaborativeDrawingSession session = new CollaborativeDrawingSession();
        session.setRoomCode(request.getRoomCode());
        session.setMode(request.getMode());
        session.setHostUsername(request.getHost());

        session.setParticipants(request.getParticipants());

        session.setStartTime(Instant.now());
        session.setDrawingEvents(new ArrayList<>());
        repository.saveSession(session);

        messagingTemplate.convertAndSend(
                "/topic/room/" + request.getRoomCode() + "/game-started",
                session
        );
        return session;
    }
    public void saveDrawingEvent(String roomCode, DrawingEventDTO event) {
        CollaborativeDrawingSession session = repository.getSession(roomCode);
        if (session != null) {
            session.getDrawingEvents().add(event);
            repository.saveSession(session);
        }
    }

    public CollaborativeDrawingSession getSession(String roomCode) {
        return repository.getSession(roomCode);
    }

}

