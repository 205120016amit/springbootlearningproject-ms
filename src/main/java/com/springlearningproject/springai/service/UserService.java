package com.springlearningproject.springai.service;

import com.springlearningproject.springai.entity.UserEntity;
import com.springlearningproject.springai.model.User;
import com.springlearningproject.springai.repository.UserRepository;

import jakarta.inject.Inject;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Inject
    private UserRepository userRepository;

    public User createUser(User user) {

        UserEntity entity = new UserEntity();

        entity.setName(user.getName());
        entity.setEmail(user.getEmail());

        UserEntity savedEntity = userRepository.save(entity);

        User response = new User();
        response.setId(savedEntity.getId());
        response.setName(savedEntity.getName());
        response.setEmail(savedEntity.getEmail());

        return response;
    }

    public List<User> getUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::toUserModel)
                .toList();
    }

    private User toUserModel(UserEntity entity) {

        User user = new User();
        user.setId(entity.getId());
        user.setName(entity.getName());
        user.setEmail(entity.getEmail());

        return user;
    }
}