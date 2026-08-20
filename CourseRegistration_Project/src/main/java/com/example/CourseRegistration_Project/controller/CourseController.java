package com.example.CourseRegistration_Project.controller;
import com.example.CourseRegistration_Project.model.Course;
import com.example.CourseRegistration_Project.model.Course_Registry;
import com.example.CourseRegistration_Project.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/courses")
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }

    @GetMapping("/courses/enrolled")
    public List<Course_Registry> showStudents() {
        return courseService.showStudents();
    }

    @PostMapping("/courses/entroll")
    public String addStudents(@RequestParam("name") String name,
                              @RequestParam("emailId") String emailID,
                              @RequestParam("courseName") String courseName){
        courseService.addStudents(name,emailID,courseName);
        return "Thank You "+name+" enrolled for "+courseName;
    }
}
