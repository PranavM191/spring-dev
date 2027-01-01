package com.pranavCodes.cruddemo.dao;

import com.pranavCodes.cruddemo.Entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class StudentDAOImpl implements StudentDAO{

    private EntityManager entityManager;

    @Autowired
    public StudentDAOImpl(EntityManager entityManager){

        this.entityManager=entityManager;
    }

    @Override
    @Transactional
    public void update(Student student){

        entityManager.merge(student);
    }

    @Override
    @Transactional
    public void delete(Integer Id) {

        Student std = entityManager.find(Student.class, Id);

        entityManager.remove(std);
    }

    @Override
    public List<Student> findByFirstName(String firstName){

        TypedQuery<Student> theQuery =
                entityManager.createQuery("SELECT s FROM Student s WHERE firstName=:theData ", Student.class);
        theQuery.setParameter("theData", firstName);

        return theQuery.getResultList();

    }

    @Override
    public List<Student> findAll(){

        TypedQuery<Student> theQuery = entityManager.createQuery("SELECT s FROM Student s ORDER BY firstName DESC", Student.class);

        return theQuery.getResultList();
    }

    @Override
    public Student findById(Integer Id){

        return entityManager.find(Student.class, Id);
    }

    @Override
    @Transactional
    public void save(Student student) {

      entityManager.persist(student);
    }

    @Override
    @Transactional
    public int deleteAll(){

        int numRowsDeleted = entityManager.createQuery("DELETE FROM Student").executeUpdate();

        return numRowsDeleted;
    }
}
