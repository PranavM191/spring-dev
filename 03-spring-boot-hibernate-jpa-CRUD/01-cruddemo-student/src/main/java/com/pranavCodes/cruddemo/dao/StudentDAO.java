package com.pranavCodes.cruddemo.dao;

import com.pranavCodes.cruddemo.Entity.Student;

import java.util.List;

public interface StudentDAO {

     void save(Student student);
     Student findById(Integer id);
     List<Student> findAll();
     List<Student> findByFirstName(String firstName);
     void update(Student student);
     void delete(Integer Id);
     int deleteAll();

}
