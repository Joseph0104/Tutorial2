package com.example.Tutorial2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Tutorial2.entities.Task;

public interface TaskRepository extends JpaRepository<Task,Integer> {


  public Task findTaskById(Integer id);
  
} 
