package com.example.Tutorial2.mappers;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

import com.example.Tutorial2.dtos.RoutineDto;
import com.example.Tutorial2.entities.Routine;


@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface RoutineMapper {

  Routine toEntity(RoutineDto routineDto);
  RoutineDto toDto(Routine routine);
  
  List<Routine> toEntity(List<RoutineDto> routinesDtoList);
  List<RoutineDto> toDto(List<Routine> routinesList);
}
