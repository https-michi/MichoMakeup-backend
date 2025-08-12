package com.michomakeup_backend.user.service;

import com.michomakeup_backend.user.model.User;


public interface UserService {
    User createUser(String name);
}