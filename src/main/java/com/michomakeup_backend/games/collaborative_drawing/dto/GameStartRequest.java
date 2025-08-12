package com.michomakeup_backend.games.collaborative_drawing.dto;


import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class GameStartRequest {
    private String roomCode;
    private String mode;
    private String host;
    private List<String> participants;
}