package com.example.taskuserapi.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "tasks")
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String status = "todo";
    private String priority;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}