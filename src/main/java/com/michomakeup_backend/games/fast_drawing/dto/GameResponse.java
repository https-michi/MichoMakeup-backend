package com.michomakeup_backend.games.fast_drawing.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class GameResponse {
    private String responderUsername;
    private String targetArtist;
    private String comment;
    private String drawingBase64;
    private String assignedWord;

}
