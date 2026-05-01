package com.example.taskmanager.dto;

import com.example.taskmanager.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@RequiredArgsConstructor
@AllArgsConstructor
public class UserCreateDto {

    @NotNull(message = "name is required")
    @Size(min = 2,max = 100 ,message = "name must have length between 2-100")
    private String name;

    @NotNull(message = "email is required")
    @Email(message = "invalid email format")
    private String email;

    @NotNull(message = "you must enter a password")
    @Size( min=4,max = 8, message = "password must be less than 8 ")
    private String password;
    private Role role;
    private LocalDate createdAt;
}
