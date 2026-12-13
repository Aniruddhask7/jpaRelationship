package com.example.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Setter
@Getter
@NoArgsConstructor

@Entity
@Table(name = "department_jpa")
public class Department {

    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank
    private String name;


    @OneToMany(mappedBy = "department")
    @JsonIgnoreProperties("department")
    private List<Student> students= new ArrayList<>();
}
