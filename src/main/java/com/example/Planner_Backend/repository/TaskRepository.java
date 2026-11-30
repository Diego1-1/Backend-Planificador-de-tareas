package com.example.Planner_Backend.repository;

import com.example.Planner_Backend.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
}