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
@RequestMapping("/users")
public class UserController {

    @Autowired private UserRepository userRepository;
    @Autowired private TaskRepository taskRepository;

    // 1. Lấy toàn bộ người dùng
    @GetMapping
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    // 2. Tạo mới người dùng
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(201).body(userRepository.save(user));
    }

    // 3. Cập nhật vai trò người dùng
    @PatchMapping("/{id}/role")
    public ResponseEntity<User> updateRole(@PathVariable Long id, @RequestBody Map<String, String> body) {
        User user = userRepository.findById(id).orElseThrow();
        user.setRole(body.get("role"));
        return ResponseEntity.ok(userRepository.save(user));
    }

    // 4. Xóa người dùng
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // 7. Liệt kê toàn bộ công việc của 1 người dùng
    @GetMapping("/{id}/tasks")
    public List<Task> getUserTasks(@PathVariable Long id) {
        return taskRepository.findByUserId(id);
    }
}