package com.example.services;

import com.example.entity.Department;
import com.example.entity.Student;
import com.example.repositery.DepartmentRepository;
import com.example.repositery.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class StudentServices {

    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    public StudentServices(StudentRepository studentRepository, DepartmentRepository departmentRepository) {
        this.studentRepository = studentRepository;
        this.departmentRepository = departmentRepository;
    }


    @Transactional
    public void createStudent(Student student, long departmentId) {
        Department department = departmentRepository.getDepartmentById(departmentId);
        if (department == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Department not found: " + departmentId);
        }
        student.setDepartment(department);

        department.getStudents().add(student);
        studentRepository.save(student);
    }


    @Transactional
    public void createStudent(Student student, long deptId, String deptName) {
        if (deptName == null || deptName.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Department name must not be blank");
        }
        Department department = departmentRepository.getDepartmentById(deptId);
        if (department == null) {
            department = new Department();
            department.setId(deptId);            // id from the request
            department.setName(deptName);
            departmentRepository.save(department);
        }



        student.setDepartment(department);
        department.getStudents().add(student);   //write in Student class
//        student.addDepartment(department);     //Helper method
        studentRepository.save(student);
    }










    @Transactional
    public List<Student> getAllStudents(){
       return studentRepository.getAllStudents();

    }



}
