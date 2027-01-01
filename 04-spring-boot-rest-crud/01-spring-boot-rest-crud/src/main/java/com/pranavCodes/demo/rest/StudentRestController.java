package com.pranavCodes.demo.rest;

import com.pranavCodes.demo.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    private List<Student> studentList;

    @PostConstruct
    private void createList(){

        studentList = new ArrayList<>();

        studentList.add(new Student("Pranav", "Misra"));
        studentList.add(new Student("Somyaa", "Mishra"));
        studentList.add(new Student("Mansi", "Mishra"));
    }

    @GetMapping("/students")
    public List<Student> getStudents(){

        return studentList;
    }

    @GetMapping("/student/{studentId}")
    public Student getStudent(@PathVariable int studentId){

        if(studentId >= studentList.size() || studentId < 0){

            throw new StudentNotFoundException("Invalid student id entered: " + studentId);
        }

        return studentList.get(studentId);
    }

}
