package com.michomakeup_backend.games.fast_drawing.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GameSession {

    private String sessionId = UUID.randomUUID().toString();
    private String roomCode;
    private GameMode mode;
    private String hostUsername;
    private List<String> participantes;

    private GameState state = GameState.WAITING;

    private int currentRound = 0;
    private List<Round> rounds;
}
