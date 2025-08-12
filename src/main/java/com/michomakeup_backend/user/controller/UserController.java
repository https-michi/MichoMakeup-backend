package com.michomakeup_backend.user.controller;

import com.michomakeup_backend.user.dto.UserDTO;
import com.michomakeup_backend.user.model.User;
import com.michomakeup_backend.user.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/create")
    public ResponseEntity<User> create(@RequestBody UserDTO dto) {
        User user = userService.createUser(dto.getName());
        return ResponseEntity.ok(user);
    }
}
