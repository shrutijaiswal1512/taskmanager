package com.example.taskmanager.service;

import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import com.example.taskmanager.dto.UserUpdateDto;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserCreateDto userCreateDto);

    UserResponseDto getById(Long id);

     Page<UserResponseDto> getAllUser(String name, String email, Role role, Pageable pageable);

    UserResponseDto updateUser(Long id, UserCreateDto dto);

    void deleteUser(Long id);

    UserResponseDto partialUpadte(Long id, UserUpdateDto dto);
}
