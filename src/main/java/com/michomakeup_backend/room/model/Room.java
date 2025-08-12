package com.michomakeup_backend.room.model;

import com.michomakeup_backend.user.model.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Room implements Serializable {
    private String id;
    private String name;
    private String code;
    private User host;
    private List<User> participants = new ArrayList<>();


    public Room(String name, User host) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.host = host;
        this.code = generateRoomCode();
        this.participants.add(host);
    }

    private String generateRoomCode() {
        return String.format("%06d", (int) (Math.random() * 1_000_000));
    }
}