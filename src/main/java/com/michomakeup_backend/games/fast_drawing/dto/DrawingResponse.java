package com.michomakeup_backend.games.fast_drawing.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DrawingResponse {
    private String drawingBase64;
    private String artistUsername;
}
