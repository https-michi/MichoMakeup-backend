package com.michomakeup_backend.games.fast_drawing.controller;

import com.michomakeup_backend.games.fast_drawing.dto.DrawingResponse;
import com.michomakeup_backend.games.fast_drawing.dto.GameResponse;
import com.michomakeup_backend.games.fast_drawing.dto.GameStartRequest;
import com.michomakeup_backend.games.fast_drawing.model.GameSession;
import com.michomakeup_backend.games.fast_drawing.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/game/fast-drawing")
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @PostMapping("/start")
    public GameSession startGame(@RequestBody GameStartRequest request) {
        return gameService.gameStart(request);
    }

    @PostMapping("/{roomCode}/submit-drawing")
    public void submitDrawing(
            @PathVariable String roomCode,
            @RequestParam String username,
            @RequestBody String drawingBase64
    ) {
        gameService.submitDrawing(roomCode, username, drawingBase64);
    }

    @GetMapping("/{roomCode}/random-drawing")
    public ResponseEntity<DrawingResponse> getRandomDrawing(
            @PathVariable String roomCode,
            @RequestParam String username
    ) {
        DrawingResponse response = gameService.getRandomDrawing(roomCode, username);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{roomCode}/submit-response")
    public void submitResponse(
            @PathVariable String roomCode,
            @RequestBody GameResponse response
    ) {
        gameService.submitResponse(roomCode, response);
    }

    @GetMapping("/{roomCode}/history")
    public List<GameResponse> getHistorial(@PathVariable String roomCode) {
        return gameService.getHistoryResponses(roomCode);
    }
}

