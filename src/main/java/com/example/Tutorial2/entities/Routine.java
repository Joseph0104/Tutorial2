package com.example.Tutorial2.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Routine {


  @Id
  @GeneratedValue
  private Integer id;
  private String routineName;

  @OneToMany(mappedBy = "routine", cascade = CascadeType.ALL)
  private List<Task> tasks = new ArrayList<>();

  
}
