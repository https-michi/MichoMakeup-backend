package com.michomakeup_backend.room.service;

import com.michomakeup_backend.room.model.Room;
import com.michomakeup_backend.user.dto.UserDTO;
import com.michomakeup_backend.user.model.User;

import java.util.List;

public interface RoomService {
    Room createRoom(String name, User host);

    Room joinRoom(String code, String username);

    Room findRoomByCode(String code);

    public List<UserDTO> getParticipants(String roomCode);

}