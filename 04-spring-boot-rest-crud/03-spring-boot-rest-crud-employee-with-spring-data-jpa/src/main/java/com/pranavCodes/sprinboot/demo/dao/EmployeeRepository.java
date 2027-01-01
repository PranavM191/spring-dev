package com.pranavCodes.sprinboot.demo.dao;

import com.pranavCodes.sprinboot.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
