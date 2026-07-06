package com.example.taskuserapi.repository;

import com.example.taskuserapi.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByPriority(String priority);
    List<Task> findByPriorityAndUserId(String priority, Long userId);
    List<Task> findByUserId(Long userId);
}
