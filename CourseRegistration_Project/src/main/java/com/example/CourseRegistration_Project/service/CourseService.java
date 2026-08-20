package com.example.CourseRegistration_Project.service;

import com.example.CourseRegistration_Project.model.Course;
import com.example.CourseRegistration_Project.model.Course_Registry;
import com.example.CourseRegistration_Project.repository.CourseRegistryRepo;
import com.example.CourseRegistration_Project.repository.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    @Autowired
    CourseRepo courseRepo;

    @Autowired
    CourseRegistryRepo courseRegistryRepo;

    public List<Course> getAllCourses() {
        return courseRepo.findAll();
    }

    public List<Course_Registry> showStudents() {
        return courseRegistryRepo.findAll();
    }

    public void addStudents(String name, String emailID, String courseName) {
        Course_Registry student=new Course_Registry(name,emailID,courseName);
        courseRegistryRepo.save(student);
    }
}
