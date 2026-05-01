package com.example.taskmanager.mapper;

import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import com.example.taskmanager.dto.UserUpdateDto;
import com.example.taskmanager.entity.Users;

public class UserMapper {

    public static UserResponseDto toDto(Users user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getCreatedAt()
        );
    }

    public static Users toEntity(UserCreateDto dto) {
        Users users = new Users();
        users.setName(dto.getName());
        users.setEmail(dto.getEmail());
        users.setPassword(dto.getPassword());
        users.setRole(dto.getRole());
        users.setCreatedAt(dto.getCreatedAt());

        return users;
    }

    public static void updateEntity(Users user, UserUpdateDto dto) {
        if (dto.getName() != null) {
            user.setName(dto.getName());
        }
        if (dto.getEmail() != null) {
            user.setEmail(dto.getEmail());

        }

    }
}

