package com.pranavCodes.cruddemo;

import com.pranavCodes.cruddemo.Entity.Student;
import com.pranavCodes.cruddemo.dao.StudentDAO;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner CommandLineRunner(StudentDAO studentDAO)
	{

		return runner -> {
//			createStudent(studentDAO);
		    createMultipleStudents(studentDAO);

//			readStudent(studentDAO);
//			displayAllStudents(studentDAO);

//			displayStudentsByFirstName(studentDAO);

//			updateStudent(studentDAO);

//			deleteStudent(studentDAO);

//			deleteAllStudents(studentDAO);
		};

	}

	public void deleteAllStudents(StudentDAO studentDAO){

		System.out.println("Deleting All students");
		int numRowsDeleted = studentDAO.deleteAll();

		System.out.println("Number of rows deleted: " + numRowsDeleted);
	}

	public void deleteStudent(StudentDAO studentDAO){

		//primary key
		int primaryKey = 1;
		System.out.println("Deleting Student with primary key: " + primaryKey);

		//delete student
		studentDAO.delete(primaryKey);

		System.out.println("Student Deleted");
	}

	public void updateStudent(StudentDAO studentDAO){

		//find Student Entity by Primary Key
        int PrimaryKey = 1;
		System.out.println("Finding Student with the Primary Key: " + PrimaryKey);
		Student std = studentDAO.findById(PrimaryKey);

		//set the first Name to Scooby
		System.out.println("Updating first Name to Scooby");
		std.setFirstName("Scooby");

		//Update in Database
		System.out.println("Merging with the datbase");
		studentDAO.update(std);

		//display the updated Entity
		System.out.println("updated entity: " + std);

	}

    public void displayStudentsByFirstName(StudentDAO studentDAO){

		List<Student> studentList = studentDAO.findByFirstName("Ayush");

		for(Student stud : studentList){
			System.out.println(stud);
		}
	}

	public void displayAllStudents(StudentDAO studentDAO){

		List<Student> studentList = studentDAO.findAll();

		for(Student stud : studentList){

			System.out.println(stud);
		}
	}

	public void readStudent(StudentDAO studentDAO){

		//create a student object
		System.out.println("Creating a student...");
		Student student = new Student("Donald", "Trump", "Donald@gmail.com");

		//save the student object
		studentDAO.save(student);

		//retrieve by id and display the student
		System.out.println("Student Saved with ID: " + student.getId());
		System.out.println("Displaying student with student id: " + student.getId());
		Student tempStud = studentDAO.findById(student.getId());
		System.out.println(studentDAO.findById(student.getId()));

	}

	public void createMultipleStudents(StudentDAO studentDAO){

		System.out.println("Creating Multiple Students...");
		Student st1 = new Student("Ayush" ,"Maithil", "ayushMaithil@gmail");
		Student st2 = new Student("Abhay" ,"Gautam", "AbhayGautam@gmail");
		Student st3 = new Student("Prabhav" ,"Tiwari", "PrabhavTiwari@gmail");

		System.out.println("Saving the students info....");
		studentDAO.save(st1);
		studentDAO.save(st2);
		studentDAO.save(st3);

		System.out.println("Students Saved. Their Generated IDs are; " + st1.getId() + " " + st2.getId() + " " + st3.getId());
	}

	public void createStudent(StudentDAO studentDAO){

		System.out.println("Creating student Object...");
		Student st1 = new Student("Ayush", "Singh", "AyushSingh@gmail.com");

		System.out.println("Saving Object in Database");
		studentDAO.save(st1);

		System.out.println("Saved Student. Genrated ID: " + st1.getId());
	}


}

