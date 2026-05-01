package com.example.taskmanager.controller;

import com.example.taskmanager.dto.LoginDto;
import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import com.example.taskmanager.service.UserAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserAuthService userAuthService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register( @RequestBody UserCreateDto userCreateDto ){
        return  ResponseEntity.ok(userAuthService.register(userCreateDto));
    }

    @PostMapping("/login")
    public ResponseEntity<String> login( @RequestBody LoginDto loginDto){
        return ResponseEntity.ok(userAuthService.login(loginDto));
    }

}
