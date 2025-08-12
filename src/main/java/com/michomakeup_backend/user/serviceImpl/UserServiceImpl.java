package com.michomakeup_backend.user.serviceImpl;

import com.michomakeup_backend.user.model.User;
import com.michomakeup_backend.user.repository.UserRedisRepository;
import com.michomakeup_backend.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserRedisRepository userRepository;

    public UserServiceImpl(UserRedisRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public User createUser(String name) {
        User user = new User(name);
        userRepository.save(user);
        return user;
    }
}