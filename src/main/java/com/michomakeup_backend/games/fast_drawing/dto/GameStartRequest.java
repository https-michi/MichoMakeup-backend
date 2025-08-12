package com.michomakeup_backend.games.fast_drawing.dto;

import com.michomakeup_backend.games.fast_drawing.model.GameMode;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class GameStartRequest {
    private String roomCode;
    private GameMode mode;
    private String host;
    private List<String> participants;
}