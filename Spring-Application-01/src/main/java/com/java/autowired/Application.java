package com.java.autowired;

import org.springframework.context.ApplicationContext;

import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application {
	
	public static void main(String[] args) {
		
//		System.out.println("Hello World");
		
		ApplicationContext context=new ClassPathXmlApplicationContext("spring6.xml");
	
		
	
		Student  student=context.getBean("student",Student.class);
		
		System.out.println(student);
	
	}

}
