package com.springlearningproject.springai.controller;

import com.springlearningproject.springai.api.HelloApi;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class ApiController implements HelloApi {
    @Override
    public ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Hello from OpenAPI!");
    }
}
