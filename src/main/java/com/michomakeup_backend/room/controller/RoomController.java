package com.michomakeup_backend.room.controller;

import com.michomakeup_backend.room.dto.JoinRoomDTO;
import com.michomakeup_backend.room.model.Room;
import com.michomakeup_backend.room.service.RoomService;
import com.michomakeup_backend.user.dto.UserDTO;
import com.michomakeup_backend.user.model.User;
import com.michomakeup_backend.user.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {
    private final RoomService roomService;
    private final UserService userService;

    public RoomController(RoomService roomService, UserService userService) {
        this.roomService = roomService;
        this.userService = userService;
    }

    @PostMapping("/create-with-user")
    public ResponseEntity<Room> createRoomWithUser(@RequestBody UserDTO dto) {
        User newUser = userService.createUser(dto.getName());
        Room newRoom = roomService.createRoom("Room of " + dto.getName(), newUser);
        return ResponseEntity.ok(newRoom);
    }

    @PostMapping("/join")
    public ResponseEntity<Room> joinRoom(@RequestBody JoinRoomDTO dto) {
        try {
            Room room = roomService.joinRoom(dto.getCode(), dto.getUsername());
            return ResponseEntity.ok(room);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @GetMapping("/{roomCode}/participants")
    public List<UserDTO> getParticipants(@PathVariable String roomCode) {
        return roomService.getParticipants(roomCode);
    }

    @GetMapping("/participants/{code}")
    public ResponseEntity<List<User>> getParticipantsByRoomCode(@PathVariable String code) {
        Room room = roomService.findRoomByCode(code);
        if (room == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(room.getParticipants());
    }
}
