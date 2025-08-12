
package com.michomakeup_backend.room.controller;

import org.springframework.messaging.handler.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class RoomWebSocketController {

    @MessageMapping("/room/{roomCode}/return")
    @SendTo("/topic/room/{roomCode}/return")
    public Map<String, Object> handleReturnToRoom(
            @DestinationVariable String roomCode,
            @Payload Map<String, Object> payload
    ) {
        return payload;
    }
}
