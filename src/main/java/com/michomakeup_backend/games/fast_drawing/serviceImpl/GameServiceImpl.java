package com.michomakeup_backend.games.fast_drawing.serviceImpl;

import com.michomakeup_backend.games.fast_drawing.dto.DrawingResponse;
import com.michomakeup_backend.games.fast_drawing.dto.GameResponse;
import com.michomakeup_backend.games.fast_drawing.dto.GameStartRequest;
import com.michomakeup_backend.games.fast_drawing.model.GameSession;
import com.michomakeup_backend.games.fast_drawing.model.GameState;
import com.michomakeup_backend.games.fast_drawing.model.Round;
import com.michomakeup_backend.games.fast_drawing.repository.GameRepositoryRedis;
import com.michomakeup_backend.games.fast_drawing.service.GameService;
import com.michomakeup_backend.games.fast_drawing.util.WordDictionary;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class GameServiceImpl implements GameService {
    private final GameRepositoryRedis gameRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public GameServiceImpl(GameRepositoryRedis gameRepository, SimpMessagingTemplate messagingTemplate) {
        this.gameRepository = gameRepository;
        this.messagingTemplate = messagingTemplate;
    }


    @Override
    public GameSession gameStart(GameStartRequest request) {
        GameSession session = new GameSession();
        session.setRoomCode(request.getRoomCode());
        session.setMode(request.getMode());
        session.setHostUsername(request.getHost());
        session.setParticipantes(request.getParticipants());
        session.setState(GameState.IN_PROGRESS);
        session.setCurrentRound(1);

        Round firstRound = new Round();
        firstRound.setNumero(1);

        Map<String, String> wordMap = new HashMap<>();
        for (String player : request.getParticipants()) {
            wordMap.put(player, WordDictionary.getRandomWord());
        }

        firstRound.setAssignedWords(wordMap);
        firstRound.setDrawings(new HashMap<>());
        firstRound.setResponse(new HashMap<>());
        firstRound.setDetailedResponses(new HashMap<>());

        session.setRounds(new ArrayList<>(List.of(firstRound)));

        gameRepository.save(session);
        messagingTemplate.convertAndSend(
                "/topic/room/" + request.getRoomCode() + "/game-started",
                session
        );
        return session;
    }

    @Override
    public void submitDrawing(String roomCode, String username, String drawingBase64) {
        GameSession session = gameRepository.findByRoomCode(roomCode);
        if (session == null) return;

        Round currentRound = session.getRounds().get(session.getCurrentRound() - 1);
        currentRound.getDrawings().put(username, drawingBase64);
        gameRepository.save(session);

        gameRepository.saveDrawing(roomCode, username, drawingBase64);

        // GUARDAMOS también la palabra asignada(si tienes problemas para implementar este modulo contactate con soporte osea el micho xd)
        //------------------------------------
        String assignedWord = currentRound.getAssignedWords().get(username);

        GameResponse drawingMeta = new GameResponse();
        drawingMeta.setTargetArtist(username);
        drawingMeta.setDrawingBase64(drawingBase64);
        drawingMeta.setAssignedWord(assignedWord);

        gameRepository.saveDrawingMeta(roomCode, username, drawingMeta);

        messagingTemplate.convertAndSend(
                "/topic/room/" + roomCode + "/player-finished",
                Map.of("username", username)
        );

        if (currentRound.getDrawings().size() == session.getParticipantes().size()) {
            messagingTemplate.convertAndSend(
                    "/topic/room/" + roomCode + "/all-finished",
                    true
            );
        }
    }

    @Override
    public DrawingResponse getRandomDrawing(String roomCode, String username) {
        GameSession session = gameRepository.findByRoomCode(roomCode);
        if (session == null) {
            throw new IllegalStateException("La sesión no existe para el código de sala: " + roomCode);
        }

        Map<String, String> allDrawings = gameRepository.getAllDrawingsFromRoom(roomCode);

        Map<String, String> otherDrawings = allDrawings.entrySet().stream()
                .filter(entry -> !entry.getKey().equals(username))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));

        if (otherDrawings.isEmpty()) {
            throw new IllegalStateException("No hay otros dibujos disponibles para mostrar.");
        }
        List<Map.Entry<String, String>> drawingEntries = new ArrayList<>(otherDrawings.entrySet());
        Collections.shuffle(drawingEntries);

        Map.Entry<String, String> selectedEntry = drawingEntries.get(0);
        String artistUsername = selectedEntry.getKey();
        String drawingBase64 = selectedEntry.getValue();

        return new DrawingResponse(drawingBase64, artistUsername);
    }

    @Override
    public void submitResponse(String roomCode, GameResponse response) {
        GameSession session = gameRepository.findByRoomCode(roomCode);
        if (session == null) return;

        String drawingKey = "drawing:" + roomCode + ":" + response.getResponderUsername();
//        String drawing = gameRepository.getDrawing(roomCode, response.getResponderUsername());
        GameResponse artistDrawing = gameRepository.getDrawingMeta(roomCode, response.getTargetArtist());
        if (artistDrawing != null) {
            response.setDrawingBase64(artistDrawing.getDrawingBase64());
            response.setAssignedWord(artistDrawing.getAssignedWord());
        }
//        response.setDrawingBase64(drawing);
        Round currentRound = session.getRounds().get(session.getCurrentRound() - 1);
        currentRound.getDetailedResponses().put(response.getResponderUsername(), response);

        gameRepository.saveResponse(roomCode, response.getResponderUsername(), response);

        if (currentRound.getDetailedResponses().size() == session.getParticipantes().size()) {
            session.setState(GameState.COMPLETE);
        }
        gameRepository.save(session);
        messagingTemplate.convertAndSend(
                "/topic/room/" + roomCode + "/response-submitted",
                response
        );
    }

    @Override
    public List<GameResponse> getHistoryResponses(String roomCode) {
        return gameRepository.getAllResponsesFromRoom(roomCode);
    }

//    @Override
//    public GameSession getGameSession(String roomCode) {
//        return gameRepository.findByRoomCode(roomCode);
//    }
}
