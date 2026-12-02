package com.example.services;

import com.example.entity.Department;
import com.example.repositery.DepartmentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServices {

    private final DepartmentRepository departmentRepo;

    public DepartmentServices(DepartmentRepository departmentRepo) {
        this.departmentRepo = departmentRepo;
    }


    @Transactional
    public void createDepartment(Department department) {
        departmentRepo.save(department);
    }

}
