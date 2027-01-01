package com.pranavCodes.sprinboot.demo.service;

import com.pranavCodes.sprinboot.demo.entity.Employee;

import java.util.List;

public interface EmployeeService {

    List<Employee> findAll();

    Employee findById(int Id);

    Employee save(Employee employee);

    void deleteById(int id);
}
