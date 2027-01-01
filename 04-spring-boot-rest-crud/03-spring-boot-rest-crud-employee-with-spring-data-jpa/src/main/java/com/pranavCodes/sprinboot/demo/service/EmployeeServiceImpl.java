package com.pranavCodes.sprinboot.demo.service;

import com.pranavCodes.sprinboot.demo.dao.EmployeeRepository;
import com.pranavCodes.sprinboot.demo.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository){

        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Employee> findAll() {

        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int Id) {

        Optional<Employee> result = employeeRepository.findById(Id);

        Employee employee = null;

        if(result.isPresent()){

            employee = result.get();
        }
        else{

            throw new RuntimeException("Employee not found with id: " + Id);
        }

        return employee;
    }

    @Override
    @Transactional
    public Employee save(Employee employee) {

        return employeeRepository.save(employee);
    }

    @Override
    @Transactional
    public void deleteById(int id) {

        employeeRepository.deleteById(id);
    }
}
