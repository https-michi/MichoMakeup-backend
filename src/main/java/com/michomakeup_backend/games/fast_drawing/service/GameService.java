package com.michomakeup_backend.games.fast_drawing.service;

import com.michomakeup_backend.games.fast_drawing.dto.DrawingResponse;
import com.michomakeup_backend.games.fast_drawing.dto.GameResponse;
import com.michomakeup_backend.games.fast_drawing.dto.GameStartRequest;
import com.michomakeup_backend.games.fast_drawing.model.GameSession;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface GameService {

    GameSession gameStart(GameStartRequest request);

    void submitDrawing(String roomCode, String username, String drawingBase64);

    DrawingResponse getRandomDrawing(String roomCode, String username);

    void submitResponse(String roomCode, GameResponse response);

    List<GameResponse> getHistoryResponses(String roomCode);

//    GameSession getGameSession(String roomCode);

}