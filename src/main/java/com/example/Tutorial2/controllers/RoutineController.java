package com.example.Tutorial2.controllers;

import java.util.List;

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

import com.example.Tutorial2.dtos.RoutineDto;
import com.example.Tutorial2.services.RoutineService;

@RestController
@RequestMapping("/api/v1/routines")
public class RoutineController {

  private final RoutineService routineService;

  @Autowired
  public RoutineController( RoutineService routineService){

    this.routineService=routineService;

  }


  @PostMapping
  public ResponseEntity<RoutineDto> createRoutine(@RequestBody RoutineDto routineDto){

    return ResponseEntity.ok(routineService.createRoutine(routineDto));

  }

  @GetMapping("/{id}")
  public ResponseEntity<RoutineDto> getRoutineById(@PathVariable("id") Integer id){

    return ResponseEntity.ok(routineService.getRoutineById(id));

  }

  @GetMapping("/allRoutines")
  public List<RoutineDto> getAllRoutines(){

    return routineService.getAllRoutines();

  }

  @PutMapping("/updateRoutine/{id}")
  public ResponseEntity<RoutineDto> updateRoutine(@PathVariable("id") Integer id, @RequestBody RoutineDto routineDto){

    return ResponseEntity.ok(routineService.updateRoutine(id,routineDto));

  }

  @DeleteMapping("/deleteRoutine/{id}")
  public ResponseEntity<RoutineDto> deleteRoutine(@PathVariable("id") Integer id){

    routineService.deleteRoutine(id);
    return ResponseEntity.ok().build();

  }
   
}
