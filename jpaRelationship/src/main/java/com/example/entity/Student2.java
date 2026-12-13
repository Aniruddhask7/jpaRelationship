package com.example.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.boot.models.annotations.internal.ImmutableAnnotation;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor

@Entity
@Table(name = "students_info")
public class Student2 {

    @Id
    private  long id;

    private String name;

    @ManyToMany    //owning side
    @JoinTable (
            name = "student_course" ,
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "course_id")
    )
    private List<Courses> course = new ArrayList<>();


    public void addCourse(Courses courses) {
        this.course.add(courses);               // owning side (Student), writes the join table row
        courses.getStudent2().add(this);        // inverse side (Courses), keeps the Java object in sync
    }

}
