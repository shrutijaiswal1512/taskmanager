package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskCreateDto;
import com.example.taskmanager.dto.TaskResponseDto;
import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Users;
import com.example.taskmanager.enums.Priority;
import com.example.taskmanager.enums.Role;
import com.example.taskmanager.enums.TaskStatus;
import com.example.taskmanager.exception.DuplicateTask;
import com.example.taskmanager.exception.TaskNotFound;
import com.example.taskmanager.mapper.TaskMapper;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;

import java.util.List;


@Service
@RequiredArgsConstructor

public class TaskServiceimpl implements TaskService {
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;



    @Override
    public TaskResponseDto createTask(TaskCreateDto dto) {


        Users user = userRepository.findById(dto.getUserId())
                .orElseThrow(() ->
                        new TaskNotFound("User not found with id " + dto.getUserId()));


        boolean exists = taskRepository
                .existsByTitleAndUserId(dto.getTitle(), dto.getUserId());
        if (exists) {
            throw new DuplicateTask(
                    "Task '" + dto.getTitle() + "' already exists for user " + dto.getUserId());
        }
        Task task= TaskMapper.toEntity(dto,user);

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new TaskNotFound("Task not found with id " + id));

        return TaskMapper.toDto(task);
    }

    @Override
//    public Page<TaskResponseDto> getTasks(TaskStatus status, String title, Priority priority,Pageable pageable) {
//       Page<Task> taskPage;
//
//       if(status!=null && title!=null){
//           taskPage=taskRepository.findByStatusAndTitleContainingIgnoreCase(status, title, pageable);
//
//       }else if(status!=null){
//           taskPage=taskRepository.findByStatus(status,pageable);
//
//       }else if(title !=null){
//           taskPage=taskRepository.findByTitleContainingIgnoreCase(title, pageable);
//       } else if (priority!=null) {
//           taskPage=taskRepository.findByPriority(priority, pageable);
//
//       } else{
//           taskPage=taskRepository.findAll(pageable);
//       }
//        return  taskPage.map(TaskMapper::toDto);
//                //taskRepository.findAll()
              // .stream()
               //.map(TaskMapper::toDto)
               //.toList();


    // Get tasks for logged-in user
    public Page<TaskResponseDto> getTasks(TaskStatus status,
                                          String title,
                                          Priority priority,
                                          Pageable pageable) {

        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        Users user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Page<Task> tasks;
       // ADMIN → get ALL tasks
        if (user.getRole() == Role.ROLE_ADMIN) {
            tasks = taskRepository.findAll(pageable);
        }else {

            //  Only user's tasks
            tasks = taskRepository.findByUserId(user.getId(), pageable);
        }
        //  Convert to DTO
        return tasks.map(TaskMapper::toDto);
        //.toList();
        }

    @Override
    public TaskResponseDto updateTask(Long id, TaskCreateDto taskCreateDto) {
        Task task=taskRepository.findById(id)
                .orElseThrow(()->new RuntimeException("user not found"));

        task.setTitle(taskCreateDto.getTitle());
        task.setDescription((taskCreateDto.getDescription()));
        task.setPriority(taskCreateDto.getPriority());
        task.setDueDate(taskCreateDto.getDueDate());

        return TaskMapper.toDto(taskRepository.save(task));
    }

    @Override
    public void deleteById(Long id) {
        if(! taskRepository.existsById(id))
            throw new RuntimeException("user not found");
         taskRepository.deleteById(id);
    }

    @Override
    public List<TaskResponseDto> getTasksforUserAndAdmin() {
        Authentication auth=SecurityContextHolder.getContext().getAuthentication();
        String email= auth.getName();
        Users user=userRepository.findByEmail(email).orElseThrow();
        if(user.getRole()== Role.ROLE_ADMIN){
            return taskRepository.findAll()
                    .stream()
                    .map(TaskMapper::toDto)
                    .toList();
        }else{
            return taskRepository.findByUserId(user.getId())
                    .stream()
                    .map(TaskMapper::toDto)
                    .toList();

        }
    }


}
