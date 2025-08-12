package com.michomakeup_backend.games.collaborative_drawing.dto;

import lombok.Data;

import java.time.Instant;

@Data
public class DrawingEventDTO {
    private String sessionId;
    private String userId;
    private String objectJson;
    private Instant timestamp;
}
