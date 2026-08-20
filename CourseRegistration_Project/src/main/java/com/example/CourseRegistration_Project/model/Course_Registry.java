package com.example.CourseRegistration_Project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Course_Registry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String emailID;
    private String courseName;

    public Course_Registry(String name,String emailID,String courseName) {
        this.name = name;
        this.emailID = emailID;
        this.courseName = courseName;
    }
}
