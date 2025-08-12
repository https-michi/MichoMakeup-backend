package com.michomakeup_backend.games.fast_drawing.model;

import com.michomakeup_backend.games.fast_drawing.dto.GameResponse;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Round {
    private int numero;
    private Map<String, String> assignedWords;
    private Map<String, String> drawings;
    private Map<String, String> response;
    private Map<String, GameResponse> detailedResponses = new HashMap<>();
}