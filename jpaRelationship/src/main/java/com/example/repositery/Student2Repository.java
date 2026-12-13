package com.example.repositery;

import com.example.entity.Student2;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class Student2Repository {

    @PersistenceContext
    private EntityManager entityManager;

    public void save(Student2 student2){
        entityManager.persist(student2);
    }


    public Student2 getStudent2ById(Long id) {
        return entityManager.find(Student2.class, id);
    }




}
