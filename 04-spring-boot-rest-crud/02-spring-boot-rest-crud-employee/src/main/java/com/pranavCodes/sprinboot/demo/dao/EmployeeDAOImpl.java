package com.pranavCodes.sprinboot.demo.dao;

import com.pranavCodes.sprinboot.demo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class EmployeeDAOImpl implements EmployeeDAO{

    public EntityManager entityManager;

    @Autowired
    public EmployeeDAOImpl(EntityManager entityManager){

        this.entityManager = entityManager;
    }

    @Override
    public List<Employee> findAll(){

        //create query
        TypedQuery<Employee> theQuery = entityManager.createQuery("FROM Employee", Employee.class);

        //execute query and store results
        List<Employee> list= theQuery.getResultList();

        //return results
        return list;

    }

    @Override
    public Employee findById(int Id) {

        return entityManager.find(Employee.class, Id);
    }

    @Override
    public Employee save(Employee employee) {

        return entityManager.merge(employee);
    }

    @Override
    public void deleteById(int id) {

        Employee emp = entityManager.find(Employee.class, id);
        entityManager.remove(emp);
    }
}
