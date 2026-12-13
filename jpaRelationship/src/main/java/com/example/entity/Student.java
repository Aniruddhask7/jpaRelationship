package com.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


@Entity
@Table(name = "student_jpa")
public class Student {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;


    @NotBlank
    private String name;


    @ManyToOne
    @JoinColumn(name = "dept_id")
    @JsonIgnoreProperties("students")
    private Department department;




//    public void addDepartment(Department department){
//        this.department = department;
//        this.department.getStudents().add(this);
//    }



}
