package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
public class Module {

   @Id
   private String moduleId;
   private String moduleName;
   private double moduleFee;
   private int duration;
   private String difficultyLevel;

   public Module()
   {
     super();
   }

 }
