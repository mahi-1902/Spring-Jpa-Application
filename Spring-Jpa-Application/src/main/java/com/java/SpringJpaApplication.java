package com.java;

import java.util.ArrayList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.java.controller.StudentController;
import com.java.entity.Address;
import com.java.entity.Laptop;
import com.java.entity.Product;
import com.java.entity.Student;
import com.java.repo.productRepo;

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

	@Autowired
	private productRepo repo;
	public productRepo getRepo() {
		return repo;
	}
	public void setRepo(productRepo repo) {
		this.repo = repo;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		
//		Student student=new Student();
//		student.setName("hello");
//		student.setAddress("world");
//		student.setEmail("hello@123");
//		
//		
//		
//		
//		Student student1=new Student();
//		student1.setName("java");
//		student1.setAddress("programming");
//		student1.setEmail("java@123");
//		
//		
//		Student student2=new Student();
//		student2.setName("madhu");
//		student2.setAddress("vzm");
//		student2.setEmail("madhu@123");
//		
//		List<Student>list=new ArrayList<Student>();
//		list.add(student);
//		list.add(student1);
//		list.add(student2);
		
//		controller.GetInsertingValues(student);
		
//	List<Student>l	=controller.GetInsertingMultipleValues(list);
	
//	System.out.println(l);
		
		
//		List<Student>l=controller.GetFindAllStudents();
//		
//		System.out.println(l);
		
		
//		controller.getDeletedByID(61);
		
//		controller.getFindById(67);
		
//		controller.getDeletedAllRecords();
		
		
		
		
//	 1.ONE TO ONE MAPPING
//   -----------------------
//		Product product=new Product();
//		product.setId(2);
//		product.setName("madhu");
//		
//		
//		Address address=new Address();
//		address.setId(3);
//		address.setVillage("pm palem");
//		address.setCity("vzm");
//		address.setProduct(product);
//		
//		product.setAddress(address);
//			
//	Product product2=repo.save(product);
//		
//	System.out.println(product2+":: "+product.getName());
//		
//
//		
//			
Product product=new Product();
product.setId(2);
product.setName("dell");



Laptop laptop=new Laptop();

laptop.setId(5);
laptop.setBrand("hp");
laptop.setCost(328493.3);
//laptop.setProduct(product);

Laptop laptop1=new Laptop();

laptop1.setId(3);
laptop1.setBrand("macbook");
laptop1.setCost(1028493.3);

List<Laptop>laptops=new ArrayList<Laptop>();

laptops.add(laptop);
laptops.add(laptop1);


product.setLaptop(laptops);



Product product2=repo.save(product);

System.out.println(product2);







		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
