package com.example.controller;

import com.example.entity.Student2;
import com.example.services.Student2Services;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student2")
public class Student2Controller {

    public Student2Services student2Services;
    public Student2Controller (Student2Services student2Services){
        this.student2Services = student2Services;
    }



    @PostMapping("/{studentId}/course/{courseId}")
    public ResponseEntity<String> enroll(@PathVariable long studentId, @PathVariable long courseId) {
        student2Services.enroll(studentId, courseId);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student enrolled in course");
    }

       @PostMapping
    public ResponseEntity<String>createStudent2(@RequestBody Student2 student2){
        student2Services.createStudent2(student2);

        return ResponseEntity.status(HttpStatus.CREATED).body("Student2 created successfully");
    }


}
