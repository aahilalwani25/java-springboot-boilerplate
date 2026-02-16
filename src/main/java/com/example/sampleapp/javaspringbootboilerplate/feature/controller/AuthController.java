package com.example.sampleapp.javaspringbootboilerplate.feature.controller;
import com.example.sampleapp.javaspringbootboilerplate.feature.dtos.response.UserResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(){
        return ResponseEntity.ok(UserResponse.builder().email("abc@gmail.com").name("aahil").build());
    }
}
