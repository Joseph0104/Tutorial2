package com.example.Tutorial2.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.example.Tutorial2.dtos.TaskDto;
import com.example.Tutorial2.entities.Task;



@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface TaskMapper {

  Task toEntity(TaskDto taskDto);
  TaskDto toDto(Task task);

  
}
