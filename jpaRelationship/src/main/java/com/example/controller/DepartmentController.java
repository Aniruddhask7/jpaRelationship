package com.example.controller;

import com.example.entity.Department;
import com.example.entity.Student;
import com.example.services.DepartmentServices;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    private final DepartmentServices departmentServ;

    public DepartmentController(DepartmentServices departmentServ) {
        this.departmentServ = departmentServ;
    }


    @PostMapping
    public ResponseEntity<String> createDepartment(@Valid @RequestBody Department department) {
        departmentServ.createDepartment(department);
        return ResponseEntity.status(HttpStatus.CREATED).body("Department created successfully");
    }


    @PostMapping("/withStudent")
    public ResponseEntity<String> createDepartmentWithStudent(@Valid @RequestBody Department department,
                                                              @RequestParam long studentId,
                                                              @RequestParam String studentName) {
        departmentServ.createDepartment(department, studentId, studentName);
        return ResponseEntity.status(HttpStatus.CREATED).body("Department and Student created successfully");
    }




}
