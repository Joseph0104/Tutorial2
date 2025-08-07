package com.example.Tutorial2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Tutorial2.entities.Routine;

public interface RoutineRepository extends JpaRepository<Routine,Integer> {

  public Routine findRoutineById(Integer id);
  
}
