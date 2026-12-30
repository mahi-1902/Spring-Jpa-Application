package com.java;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.java.controller.StudentController;
import com.java.entity.Student;

@SpringBootApplication
public class SpringJpaApplication  implements CommandLineRunner{

	@Autowired
	private StudentController controller;
	public StudentController getController() {
		return controller;
	}

	public void setController(StudentController controller) {
		this.controller = controller;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
		Student student=new Student();
		student.setName("hello");
		student.setAddress("world");
		student.setEmail("hello@123");
		
		Student student1=new Student();
		student1.setName("java");
		student1.setAddress("programming");
		student1.setEmail("java@123");
		
		
		Student student2=new Student();
		student2.setName("madhu");
		student2.setAddress("vzm");
		student2.setEmail("madhu@123");
		
		List<Student>list=new ArrayList<Student>();
		list.add(student);
		list.add(student1);
		list.add(student2);
		
//		controller.GetInsertingValues(student);
		
//	List<Student>l	=controller.GetInsertingMultipleValues(list);
	
//	System.out.println(l);
		
		
//		List<Student>l=controller.GetFindAllStudents();
//		
//		System.out.println(l);
		
		
//		controller.getDeletedByID(61);
		
//		controller.getFindById(67);
		
//		controller.getDeletedAllRecords();
		
	}

}
