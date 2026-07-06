package com.example.taskuserapi.controller;

import com.example.taskuserapi.entity.Task;
import com.example.taskuserapi.entity.User;
import com.example.taskuserapi.repository.TaskRepository;
import com.example.taskuserapi.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired private TaskRepository taskRepository;
    @Autowired private UserRepository userRepository;

    // 1. Lấy toàn bộ công việc, hoặc lọc theo priority/userId (mục 5, 6)
    @GetMapping
    public List<Task> getTasks(
            @RequestParam(required = false) String priority,
            @RequestParam(required = false) Long userId) {
        if (priority != null && userId != null) {
            return taskRepository.findByPriorityAndUserId(priority, userId);
        } else if (priority != null) {
            return taskRepository.findByPriority(priority);
        }
        return taskRepository.findAll();
    }

    // 2. Tạo mới công việc
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        Task saved = taskRepository.save(task);
        return ResponseEntity.status(201).body(saved);
    }

    // 3. Cập nhật trạng thái công việc
    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body) {
        Task task = taskRepository.findById(id).orElseThrow();
        task.setStatus(body.get("status"));
        return ResponseEntity.ok(taskRepository.save(task));
    }

    // 4. Xóa công việc
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 8. Gắn công việc cho người dùng
    @PatchMapping("/{id}/assign")
    public ResponseEntity<Task> assignTask(@PathVariable Long id, @RequestBody Map<String, Long> body) {
        Task task = taskRepository.findById(id).orElseThrow();
        User user = userRepository.findById(body.get("userId")).orElseThrow();
        task.setUser(user);
        return ResponseEntity.ok(taskRepository.save(task));
    }
}
