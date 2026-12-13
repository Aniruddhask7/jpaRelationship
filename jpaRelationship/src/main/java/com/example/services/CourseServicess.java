package com.example.services;

import com.example.entity.Courses;
import com.example.repositery.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServicess {

    public CourseRepository courseRepository;
    public CourseServicess(CourseRepository courseRepository){
        this.courseRepository =courseRepository;
    }

    @Transactional
    public void createCourse(Courses courses){
        courseRepository.save(courses);
    }


    public List<Courses> getAllCourses() {
        return courseRepository.getAllCourses();
    }




}
