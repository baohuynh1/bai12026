package com.example.taskuserapi.repository;

import com.example.taskuserapi.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
