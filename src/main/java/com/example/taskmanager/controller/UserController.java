package com.example.taskmanager.controller;

import com.example.taskmanager.dto.UserCreateDto;
import com.example.taskmanager.dto.UserResponseDto;
import com.example.taskmanager.dto.UserUpdateDto;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.enums.Role;
import com.example.taskmanager.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserResponseDto createUser(@RequestBody @Valid UserCreateDto userCreateDto){
        return userService.createUser(userCreateDto);
    }
    @GetMapping("/{id:\\d+}")
    public UserResponseDto findById(@PathVariable Long id){
        return userService.getById(id);
    }

    @GetMapping
    public Page<UserResponseDto> getAllUser(@RequestParam (required = false) String name,
                                            @RequestParam(required = false)String email,
                                            @RequestParam(required = false) Role role,

                                            Pageable pageable)

            {
        return userService.getAllUser(name,email,role,pageable);
    }

    @PutMapping("/{id:\\d+}")
    public  UserResponseDto UpdateUser(@PathVariable Long id,
                                       @RequestBody UserCreateDto dto){
        return userService.updateUser(id,dto);
    }
    @DeleteMapping("/{id:\\d+}")
    public void deleteUser(@PathVariable Long id){
         userService.deleteUser(id);
    }
    @PatchMapping("/{id:\\d+}")
    public UserResponseDto partialUpdate(@PathVariable Long id,
                                         @RequestBody UserUpdateDto dto){
        Object service;
        return userService.partialUpadte(id,dto);
    }


}
