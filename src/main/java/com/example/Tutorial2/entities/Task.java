package com.example.Tutorial2.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Task {


  @Id
  @GeneratedValue
  private Integer id;
  private String description;

  @ManyToOne
  @JoinColumn( name = "routineId",nullable = false )
  @JsonIgnore
  private Routine routine;

  
}
