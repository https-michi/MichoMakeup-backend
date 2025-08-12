package com.michomakeup_backend.games.collaborative_drawing.model;

import com.michomakeup_backend.games.collaborative_drawing.dto.DrawingEventDTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CollaborativeDrawingSession {
    private String sessionId = UUID.randomUUID().toString();
    private String roomCode;
    private String mode;
    private List<String> participants;
    private String hostUsername;
    private Instant startTime;
    private List<DrawingEventDTO> drawingEvents;
}
