package com.example.taskmanager.controller;

import com.example.taskmanager.dto.TaskCreateDto;
import com.example.taskmanager.dto.TaskResponseDto;
import com.example.taskmanager.enums.Priority;
import com.example.taskmanager.enums.TaskStatus;
import com.example.taskmanager.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;



    @PostMapping
    public TaskResponseDto createTask(@RequestBody  @Valid TaskCreateDto dto){

        return taskService.createTask(dto);
    }
    @GetMapping("/{id:\\d+}")
    public ResponseEntity<TaskResponseDto>getById(@PathVariable Long id){
        return ResponseEntity.ok(taskService.getTaskById(id)) ;
    }
    @GetMapping
    public Page<TaskResponseDto> FindAllTask(
            @RequestParam(required = false)TaskStatus status,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) Priority priority,
            @PageableDefault(size=5) Pageable pageable
            ){

        return taskService.getTasks(status, title, priority,pageable);
    }
//    @GetMapping
//    public List<TaskResponseDto> getTasks(){
//        return  taskService.getTasksforUserAndAdmin();
//    }



  @PutMapping("/{id:\\d+}")
    public TaskResponseDto updateTask(@PathVariable Long id,@RequestBody  TaskCreateDto taskCreateDto){
        return taskService.updateTask(id,taskCreateDto);
  }

  @DeleteMapping("/{id:\\d+}")
    public void deleteTask(@PathVariable Long id){
       taskService.deleteById(id);
  }

}

