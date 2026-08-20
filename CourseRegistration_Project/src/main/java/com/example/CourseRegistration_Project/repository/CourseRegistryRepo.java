package com.example.CourseRegistration_Project.repository;


import com.example.CourseRegistration_Project.model.Course_Registry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRegistryRepo extends JpaRepository<Course_Registry,Integer> {
}
