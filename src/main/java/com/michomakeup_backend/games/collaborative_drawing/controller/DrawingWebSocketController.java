package com.michomakeup_backend.games.collaborative_drawing.controller;

import com.michomakeup_backend.games.collaborative_drawing.dto.DrawingPoint;
import org.springframework.messaging.handler.annotation.*;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class DrawingWebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    public DrawingWebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/room/{roomCode}/drawing")
    public void handleDrawingPoint(@DestinationVariable String roomCode, DrawingPoint drawingPoint) {
        long now = System.currentTimeMillis();
        long latency = now - drawingPoint.getTimestamp();

        System.out.println("Latencia recibida en backend desde user " + drawingPoint.getUserId() +
                " en sala " + roomCode + ": " + latency + " ms");

        messagingTemplate.convertAndSend("/topic/room/" + roomCode + "/drawing", drawingPoint);
        // drawingService.saveDrawingPoint(roomCode, drawingPoint);
    }

    @MessageMapping("/room/{roomCode}/sync-request")
    public void handleSyncRequest(@DestinationVariable String roomCode, Map<String, Object> request) {
        messagingTemplate.convertAndSend("/topic/room/" + roomCode + "/sync-request", request);
    }

    @MessageMapping("/room/{roomCode}/canvas-state")
    public void handleCanvasState(@DestinationVariable String roomCode, Map<String, Object> canvasState) {
        messagingTemplate.convertAndSend("/topic/room/" + roomCode + "/canvas-state", canvasState);
    }
}
