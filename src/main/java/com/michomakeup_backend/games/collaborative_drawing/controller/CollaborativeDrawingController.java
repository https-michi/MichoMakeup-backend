package com.michomakeup_backend.games.collaborative_drawing.controller;


import com.michomakeup_backend.games.collaborative_drawing.dto.GameStartRequest;
import com.michomakeup_backend.games.collaborative_drawing.model.CollaborativeDrawingSession;
import com.michomakeup_backend.games.collaborative_drawing.service.CollaborativeDrawingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/collaborative")
@RequiredArgsConstructor
public class CollaborativeDrawingController {

    private final CollaborativeDrawingService drawingService;

    @PostMapping("/start")
    public ResponseEntity<CollaborativeDrawingSession> startGame(@RequestBody GameStartRequest request) {
        CollaborativeDrawingSession session = drawingService.startSession(request);
        return ResponseEntity.ok(session);
    }


















    @GetMapping("/{roomCode}")
    public ResponseEntity<CollaborativeDrawingSession> getSession(@PathVariable String roomCode) {
        CollaborativeDrawingSession session = drawingService.getSession(roomCode);
        if (session != null) {
            return ResponseEntity.ok(session);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}
