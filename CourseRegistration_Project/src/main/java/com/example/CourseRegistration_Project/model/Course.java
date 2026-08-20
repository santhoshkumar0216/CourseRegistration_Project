package com.example.CourseRegistration_Project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Course {

    @Id
    private String course_id;
    private String Course_name;
    private String trainer;
    private int duration;
}
