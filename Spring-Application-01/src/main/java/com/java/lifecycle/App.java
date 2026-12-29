package com.java.lifecycle;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {

	public static void main(String[] args) {
		
		AbstractApplicationContext context=new ClassPathXmlApplicationContext("spring5.xml");
		
//		
//		Student student=context.getBean("student",Student.class);
//		
//		System.out.pr intln(student);
//		
		context.registerShutdownHook();
//	}
		
		
		
		Product product=(Product)context.getBean("product");
		
		
		System.out.println(product);
		
	}
}
