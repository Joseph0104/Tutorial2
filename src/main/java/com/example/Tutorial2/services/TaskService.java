package com.example.Tutorial2.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Tutorial2.dtos.TaskDto;
import com.example.Tutorial2.entities.Routine;
import com.example.Tutorial2.entities.Task;
import com.example.Tutorial2.mappers.TaskMapper;
import com.example.Tutorial2.repositories.RoutineRepository;
import com.example.Tutorial2.repositories.TaskRepository;

@Service
public class TaskService {

  @Autowired
  RoutineRepository routineRepository;

  @Autowired
  private TaskRepository taskRepository;


  private final TaskMapper taskMapper;
  @Autowired
  public TaskService( TaskMapper taskMapper){

    this.taskMapper=taskMapper;

  }

  public TaskDto createTask( Integer routineId, TaskDto taskDto){
   
    Optional<Routine> routineOptional = routineRepository.findById(routineId);

    if ( routineOptional.isPresent()) {

      Task task = taskMapper.toEntity(taskDto);   
      Routine routine = routineOptional.get();
      task.setRoutine(routine);
      taskRepository.save(task); 

      return taskMapper.toDto(task); 
    }
    else{
      throw new RuntimeException( "Routine not found: " + routineId);
    }
   
  }

  public TaskDto getTaskById(Integer id){

    Task task = taskRepository.findTaskById(id);

    return taskMapper.toDto(task);

  }

  public TaskDto updateTask(Integer id, TaskDto taskDto){

    Task task = taskRepository.findTaskById(id);

    task.setDescription(taskDto.getDescription());
    task = taskRepository.save(task);

    return taskMapper.toDto(task);

  }

  public void deleteTask(Integer id){

    taskRepository.deleteById(id);

  }
 
}
