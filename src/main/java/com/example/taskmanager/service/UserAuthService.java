package com.example.taskmanager.service;

import com.example.taskmanager.dto.LoginDto;
import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import org.jspecify.annotations.Nullable;

public interface UserAuthService {
     String login(LoginDto loginDto) ;


    UserResponseDto register(UserCreateDto userCreateDto) ;
}
