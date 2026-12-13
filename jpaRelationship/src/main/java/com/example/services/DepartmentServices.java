package com.example.services;

import com.example.entity.Department;
import com.example.entity.Student;
import com.example.repositery.DepartmentRepository;
import com.example.repositery.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServices {

    private final DepartmentRepository departmentRepo;
    private final StudentRepository studentRepository;

    public DepartmentServices(DepartmentRepository departmentRepo, StudentRepository studentRepository) {
        this.departmentRepo = departmentRepo;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createDepartment(Department department) {
        departmentRepo.save(department);
    }

    // order is (Department, studentId, studentName) to match the controller call
    @Transactional
    public void createDepartment(Department department, long studentId, String studentName) {
        departmentRepo.save(department);              // parent first

        Student student = new Student();
        student.setId(studentId);
        student.setName(studentName);
        student.setDepartment(department);

        department.getStudents().add(student);

        studentRepository.save(student);              // child second
    }
}