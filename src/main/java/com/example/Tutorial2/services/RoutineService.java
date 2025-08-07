package com.example.Tutorial2.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Tutorial2.dtos.RoutineDto;
import com.example.Tutorial2.entities.Routine;
import com.example.Tutorial2.entities.Task;
import com.example.Tutorial2.mappers.RoutineMapper;
import com.example.Tutorial2.repositories.RoutineRepository;

@Service
public class RoutineService {


  @Autowired
  RoutineRepository routineRepository;


  private final RoutineMapper routineMapper;

  @Autowired
  public RoutineService( RoutineMapper routineMapper){

    this.routineMapper=routineMapper;

  }

  public RoutineDto createRoutine(RoutineDto routineDto){

    Routine routine = routineMapper.toEntity(routineDto);
    List<Task> tasks = routine.getTasks();

    if(tasks != null){
      for(Task task : tasks){
        task.setRoutine(routine); 
      }
    }

    routineRepository.save(routine);
    return routineMapper.toDto(routine);

  }

  public List<RoutineDto> getAllRoutines(){

    return routineMapper.toDto(routineRepository.findAll());
  
  }

  public RoutineDto getRoutineById(Integer id){

    Routine routine = routineRepository.findRoutineById(id);

    return routineMapper.toDto(routine);

  }

  public RoutineDto updateRoutine(Integer id, RoutineDto routineDto){

    Routine routine = routineRepository.findRoutineById(id);

    routine.setRoutineName(routineDto.getRoutineName());
    routine = routineRepository.save(routine);

    return routineMapper.toDto(routine);

  }

  public void deleteRoutine(Integer id){

    routineRepository.deleteById(id);

  }
  
  
}
