package com.example.Tutorial2.dtos;

import java.util.ArrayList;

import com.example.Tutorial2.entities.Task;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoutineDto {

  private Integer id;
  private String routineName;
  private ArrayList<Task> tasks = new ArrayList<>();
  
}
