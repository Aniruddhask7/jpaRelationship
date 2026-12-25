package com.example.services;


import com.example.entity.Courses;
import com.example.entity.Student2;
import com.example.repositery.CourseRepository;
import com.example.repositery.Student2Repository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

@Service
public class Student2Services {

    public Student2Repository student2Repository;
    public CourseRepository courseRepository;
    public Student2Services(Student2Repository student2Repository , CourseRepository courseRepository){
        this.student2Repository = student2Repository;
        this.courseRepository = courseRepository;
    }




    @Transactional
    public void enroll(long studentId, long courseId) {
        Student2 student = student2Repository.getStudent2ById(studentId);
        Courses course = courseRepository.getCoursesById(courseId);

        if (student == null || course == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student or course not found");
        }

        student.addCourse(course);     // no save() needed, the transaction writes it on commit
    }


      @Transactional
    public void createStudent2(Student2 student2){
        student2Repository.save(student2);
    }





}
