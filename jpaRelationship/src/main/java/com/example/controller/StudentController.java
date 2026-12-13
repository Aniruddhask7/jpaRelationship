package com.example.controller;

import com.example.entity.Student;
import com.example.services.StudentServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentServices studServ;

    public StudentController(StudentServices studServ) {
        this.studServ = studServ;
    }

    @PostMapping("/{dept_id}")
    public ResponseEntity<String> createStudent(@Valid @RequestBody Student student,
                                                @PathVariable("dept_id") long departmentId) {
        studServ.createStudent(student, departmentId);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student created successfully");
    }

    @PostMapping("/withDepartment")
    public ResponseEntity<String> createStudentWithDepartment(@Valid @RequestBody Student student,
                                                              @RequestParam long deptId,
                                                              @RequestParam String deptName) {
        studServ.createStudent(student, deptId, deptName);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student and department created successfully");
    }

    @GetMapping
    public List<Student> getAllStudents(){
        return studServ.getAllStudents();
    }

}
