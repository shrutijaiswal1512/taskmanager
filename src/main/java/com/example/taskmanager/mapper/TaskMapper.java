package com.example.taskmanager.mapper;

import com.example.taskmanager.dto.TaskCreateDto;
import com.example.taskmanager.dto.TaskResponseDto;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Users;
import com.example.taskmanager.enums.TaskStatus;

public class TaskMapper {

    public static TaskResponseDto toDto(Task task){
        return new TaskResponseDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getUser().getId()

        );

    }
    public static Task toEntity(TaskCreateDto dto, Users user){
    Task  task= new Task();
    task.setTitle(dto.getTitle());
    task.setDescription(dto.getDescription());
    task.setPriority(dto.getPriority());
    task.setDueDate(dto.getDueDate());
    task.setStatus(TaskStatus.TODO);
    task.setUser(user);
    return task;
    }

}
