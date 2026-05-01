package com.example.taskmanager.dto;

import com.example.taskmanager.enums.Priority;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TaskCreateDto {

    @NotNull(message = "UserId required")
    private Long userId;

    @NotNull(message = "it cant not be null")
    @Size(max = 70, message="maximum size can be 70")
    private String title;


    private String description;

    @NotNull(message = "priority is required")
    private Priority priority;

    @NotNull(message = "due date is required")
    private LocalDate dueDate;



}
