package com.java.p.Scheme;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App3 {

	public static void main(String[] args) {
		
		ApplicationContext context=new ClassPathXmlApplicationContext("spring3.xml");
		
		Emp emp=context.getBean("emp",Emp.class);
		
		System.out.println(emp);
	}
}
