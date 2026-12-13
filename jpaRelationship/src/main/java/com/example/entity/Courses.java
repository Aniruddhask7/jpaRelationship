package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "courses")
public class Courses {

    @Id
    private  long id;

    private String name;


    @ManyToMany(mappedBy = "course")
    private List<Student2>student2 = new ArrayList<>();

}
