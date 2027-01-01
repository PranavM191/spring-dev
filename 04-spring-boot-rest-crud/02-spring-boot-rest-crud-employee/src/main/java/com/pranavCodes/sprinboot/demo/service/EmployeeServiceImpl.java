package com.pranavCodes.sprinboot.demo.service;

import com.pranavCodes.sprinboot.demo.dao.EmployeeDAO;
import com.pranavCodes.sprinboot.demo.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeDAO employeeDAO;

    public EmployeeServiceImpl(EmployeeDAO employeeDAO){

        this.employeeDAO = employeeDAO;
    }

    @Override
    public List<Employee> findAll() {

        return employeeDAO.findAll();
    }

    @Override
    public Employee findById(int Id) {

        return employeeDAO.findById(Id);
    }

    @Override
    @Transactional
    public Employee save(Employee employee) {

        return employeeDAO.save(employee);
    }

    @Override
    @Transactional
    public void deleteById(int id) {

        employeeDAO.deleteById(id);
    }
}
