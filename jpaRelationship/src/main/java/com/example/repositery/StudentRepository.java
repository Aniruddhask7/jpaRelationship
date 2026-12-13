package com.example.repositery;

import com.example.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Student student){
        entityManager.persist(student);
    }


    public List<Student> getAllStudents(){
        return entityManager
                .createQuery("select s from Student s left join fetch s.department order by s.id", Student.class)
                .getResultList();
    }
}
