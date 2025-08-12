package com.michomakeup_backend.room.serviceImpl;

import com.michomakeup_backend.room.model.Room;
import com.michomakeup_backend.room.repository.RoomRepositoryRedis;
import com.michomakeup_backend.room.service.RoomService;
import com.michomakeup_backend.user.dto.UserDTO;
import com.michomakeup_backend.user.model.User;
import com.michomakeup_backend.user.service.UserService;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoomServiceImpl implements RoomService {

    private final RoomRepositoryRedis roomRepository;
    private final UserService userService;
    private final SimpMessagingTemplate messagingTemplate;

    public RoomServiceImpl(RoomRepositoryRedis roomRepository, UserService userService, SimpMessagingTemplate messagingTemplate) {
        this.roomRepository = roomRepository;
        this.userService = userService;
        this.messagingTemplate = messagingTemplate;
    }

    @Override
    public Room createRoom(String name, User host) {
        Room room = new Room(name, host);
        roomRepository.save(room);
        messagingTemplate.convertAndSend("/topic/room/" + room.getCode() + "/participants",
                room.getParticipants());

        return room;
    }

    @Override
    public Room joinRoom(String code, String username) {
        Room room = roomRepository.findByCode(code);
        if (room == null) {
            throw new IllegalArgumentException("Room not found with code: " + code);
        }
        User newUser = userService.createUser(username);
        boolean alreadyJoined = room.getParticipants().stream()
                .anyMatch(user -> user.getName().equalsIgnoreCase(username));

        if (!alreadyJoined) {
            room.getParticipants().add(newUser);
            roomRepository.save(room);
        }

        messagingTemplate.convertAndSend("/topic/room/" + code,
                username + " se ha unido a la sala.");

        messagingTemplate.convertAndSend("/topic/room/" + code + "/participants",
                room.getParticipants());
        return room;
    }

    @Override
    public Room findRoomByCode(String code) {
        return roomRepository.findByCode(code);
    }

    @Override
    public List<UserDTO> getParticipants(String roomCode) {
        Room room = roomRepository.findByCode(roomCode);
        if (room == null) {
            throw new RuntimeException("Room not found");
        }
        return room.getParticipants().stream()
                .map(user -> new UserDTO(user.getName()))
                .toList();
    }
}