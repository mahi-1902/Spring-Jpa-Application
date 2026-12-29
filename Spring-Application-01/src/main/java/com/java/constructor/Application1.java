package com.java.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Application1 {
	
	public static void main(String[] args) {
		
		
		ApplicationContext context=new ClassPathXmlApplicationContext("spring1.xml");
		
	Employee e	=context.getBean("emp",Employee.class);
		
	System.out.println(e);
	}

}
