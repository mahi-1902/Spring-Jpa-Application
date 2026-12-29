package com.java;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.java.bean.Student;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    
    	
    	ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
    	
    Student student=context.getBean("student",Student.class);
        
    System.out.println(student);
        
    }
}
