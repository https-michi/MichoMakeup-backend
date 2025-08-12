package com.michomakeup_backend.websocket.controller;

//import com.michomakeup_backend.websocket.dto.MessageDTO;
//import org.springframework.messaging.handler.annotation.DestinationVariable;
//import org.springframework.messaging.handler.annotation.MessageMapping;
//import org.springframework.messaging.handler.annotation.SendTo;
//import org.springframework.stereotype.Controller;
//
//@Controller
//public class ChatController {
//
//    // Ruta: /app/chat/room/{roomId}
//    @MessageMapping("/chat/room/{roomId}")
//    @SendTo("/topic/room/{roomId}")
//    public MessageDTO sendMessageToRoom(@DestinationVariable String roomId, MessageDTO message) {
//        return message;
//    }
//}