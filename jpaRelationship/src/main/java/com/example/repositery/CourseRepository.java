package com.example.repositery;

import com.example.entity.Courses;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jdk.jfr.Percentage;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CourseRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Courses courses){
        entityManager.persist(courses);
    }

    public Courses getCoursesById(Long id) {
        return entityManager.find(Courses.class, id);
    }

    public List<Courses> getAllCourses() {
        return entityManager
                .createQuery("select distinct c from Course c left join fetch c.students order by c.id", Courses.class)
                .getResultList();
    }

    public Courses getCourseById(Long id) { return entityManager.find(Courses.class, id); }


}
