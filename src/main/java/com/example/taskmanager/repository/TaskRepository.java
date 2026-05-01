package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.enums.Priority;
import com.example.taskmanager.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task,Long> {
    Optional<Task> findByTitle(String title);
    boolean existsByTitleAndUserId(String title,Long id);

    // pagination only


    //filter by status
    Page<Task> findByStatus(TaskStatus status ,Pageable pageable);

    Page<Task> findByTitleContainingIgnoreCase(String title,Pageable pageable);

    Page<Task> findByPriority(Priority priority,Pageable pageable);

    //filter+search
    Page<Task> findByStatusAndTitleContainingIgnoreCase(
            TaskStatus status,
            String title,
            Pageable pageable
    );


   Page<Task> findByUserId(Long id, Pageable pageable);
    List<Task> findByUserId(Long id);
}
