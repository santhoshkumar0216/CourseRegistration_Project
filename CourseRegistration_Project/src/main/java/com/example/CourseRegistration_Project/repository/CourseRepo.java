package com.example.CourseRegistration_Project.repository;

import com.example.CourseRegistration_Project.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepo extends JpaRepository<Course,String> {
}
