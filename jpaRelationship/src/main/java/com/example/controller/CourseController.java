package com.example.controller;

import com.example.entity.Courses;
import com.example.services.CourseServicess;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/course")
public class CourseController {


    public CourseServicess courseServicess;
    public CourseController(CourseServicess courseServicess){
        this.courseServicess = courseServicess;
    }


    @PostMapping()
    public ResponseEntity<String>createCourse(@RequestBody Courses courses){
        courseServicess.createCourse(courses);

        return ResponseEntity.status(HttpStatus.CREATED).body("Course created successfully");
    }

    @GetMapping
    public List<Courses> getAllCourses() {
        return courseServicess.getAllCourses();
    }


}
