package com.michomakeup_backend.games.collaborative_drawing.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Data
public class DrawingPoint {
    private double x;
    private double y;
    private String userId;
    private String color;
    private int brushWidth;
    private String brushType;
    private boolean isDrawing;
    private long timestamp;
    private Integer density;

    public DrawingPoint() {
    }

    public DrawingPoint(double x, double y, String userId, String color, int brushWidth,
                        String brushType, boolean isDrawing, long timestamp) {
        this.x = x;
        this.y = y;
        this.userId = userId;
        this.color = color;
        this.brushWidth = brushWidth;
        this.brushType = brushType;
        this.isDrawing = isDrawing;
        this.timestamp = timestamp;
    }
}