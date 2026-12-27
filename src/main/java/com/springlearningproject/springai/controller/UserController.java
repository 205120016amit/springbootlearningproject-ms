package com.springlearningproject.springai.controller;

import com.springlearningproject.springai.api.UsersApi;
import com.springlearningproject.springai.entity.UserEntity;
import com.springlearningproject.springai.model.User;
import com.springlearningproject.springai.repository.UserRepository;
import com.springlearningproject.springai.service.UserService;

import jakarta.inject.Inject;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserController implements UsersApi {

    @Inject
    private UserService userService;

    @Override
    public ResponseEntity<User> createUser(User user) {

        User savedUser = userService.createUser(user);

        return ResponseEntity.status(201).body(savedUser); //New User is being created here.
    }

    @Override
    public ResponseEntity<List<User>> getUsers() {

        List<User> users = userService.getUsers();

        return ResponseEntity.ok(users);
    }
}