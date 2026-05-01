package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskCreateDto;
import com.example.taskmanager.dto.TaskResponseDto;
import com.example.taskmanager.enums.Priority;
import com.example.taskmanager.enums.TaskStatus;
import com.example.taskmanager.repository.TaskRepository;
import org.jspecify.annotations.Nullable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;


public interface TaskService {

    TaskResponseDto createTask(TaskCreateDto dto);

     TaskResponseDto getTaskById(Long id);


    Page<TaskResponseDto> getTasks(TaskStatus status, String title, Priority priority, Pageable pageable);

    TaskResponseDto updateTask(Long id, TaskCreateDto taskCreateDto);

     void deleteById(Long id);

    List<TaskResponseDto> getTasksforUserAndAdmin();
}
