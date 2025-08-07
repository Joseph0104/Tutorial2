package com.example.Tutorial2.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Tutorial2.dtos.TaskDto;
import com.example.Tutorial2.services.TaskService;

@RestController
@RequestMapping("/api/v1/tasks")
public class TaskController {

  private final TaskService taskService;

  @Autowired
  public TaskController( TaskService taskService){

    this.taskService=taskService;

  }


  @PostMapping("/{routineId}")
  public ResponseEntity<TaskDto> createTask(@PathVariable("routineId") Integer routineId, @RequestBody TaskDto taskDto){

    return ResponseEntity.ok(taskService.createTask(routineId, taskDto));

  }

  @GetMapping("/{id}")
  public ResponseEntity<TaskDto> getTaskById(@PathVariable("id") Integer id){

    return ResponseEntity.ok(taskService.getTaskById(id));

  }

  @PutMapping("/updateTask/{id}")
  public ResponseEntity<TaskDto> updateTask(@PathVariable("id") Integer id, @RequestBody TaskDto taskDto){

    return ResponseEntity.ok(taskService.updateTask(id,taskDto));

  }

  @DeleteMapping("/deleteTask/{id}")
  public ResponseEntity<TaskDto> deleteTask(@PathVariable("id") Integer id){

    taskService.deleteTask(id);
    return ResponseEntity.ok().build();

  }
  
}
