package com.pranavCodes.sprinboot.demo;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.pranavCodes.sprinboot.demo.entity.Employee;
import com.pranavCodes.sprinboot.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {

    private EmployeeService employeeService;
    private ObjectMapper objectMapper;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService, ObjectMapper objectMapper){

        this.objectMapper = objectMapper;
        this.employeeService = employeeService;
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){

        return employeeService.findAll();
    }

    // get single employee from /api/employees/{employee}
    @GetMapping("/employees/{EmployeeId}")
    public Employee getEmployee(@PathVariable int EmployeeId){

        Employee employee = employeeService.findById(EmployeeId);

        if(employee == null ){

            throw new RuntimeException("No employee found with Id- " + EmployeeId);
        }

        return employee;
    }

    //add a single employee POST method - api/employees
    @PostMapping("/employees")
    public Employee insertEmployee(@RequestBody Employee employee){

        //make id zero if id already provided
        employee.setId(0);

        //add employee
        Employee addedEmployee = employeeService.save(employee);

        return addedEmployee;

    }

    //update employee put method - api/employees
    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee){

        Employee updatedEmployee = employeeService.save(employee);

        return updatedEmployee;
    }

    //patch employee - /employees/{employeeId}
    @PatchMapping("/employees/{EmployeeId}")
    public Employee patchEmployee(@PathVariable int EmployeeId, @RequestBody Map<String, Object> patchEmployee){

        Employee tempEmployee = employeeService.findById(EmployeeId);

        //check if Employee exists or not
        if(tempEmployee == null ){

            throw new RuntimeException("Employee does not exist with id: " + EmployeeId);
        }

        //check if there is Id in the patch
        if(patchEmployee.containsKey("id")){

            throw new RuntimeException("Cannot provide Primary Key in patch");
        }

        //apply
        Employee patchedEmployee = apply(patchEmployee, tempEmployee);

        Employee dbEmployee = employeeService.save(patchedEmployee);

        return dbEmployee;
    }

    //apply method for patch
    private Employee apply(Map<String, Object> patchEmployee, Employee tempEmployee) {

        ObjectNode employeeNode = objectMapper.convertValue(tempEmployee, ObjectNode.class);
        ObjectNode patchNode = objectMapper.convertValue(patchEmployee, ObjectNode.class);

        employeeNode.setAll(patchNode);

        Employee employee = objectMapper.convertValue(employeeNode, Employee.class);

        return employee;
    }

    //delete mapping - /employees/{EmlployeeId}
    @DeleteMapping("/employees/{EmployeeId}")
    public void deleteEmployee(@PathVariable int EmployeeId){

        //find employee
        Employee tempEmployee = employeeService.findById(EmployeeId);

        //check if exists or not
        if(tempEmployee == null){

            throw new RuntimeException("Employee with id: " + EmployeeId + "does not exist!");
        }

        //delete employee
        employeeService.deleteById(EmployeeId);
    }

}
