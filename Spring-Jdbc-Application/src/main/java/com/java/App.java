package com.java;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.java.Helper.StudentDaoHelper;
import com.java.bean.Student;
import com.java.dao.StudentDao;
import com.java.dao.StudentDaoImp;

public class App {
    public static void main(String[] args) {

    	
    	ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
    	
    	
    	
        StudentDaoImp dao=context.getBean("studentdao",StudentDaoImp.class);
//      dao.GetCreateingTable();
        
        Student student=new Student();
        student.setId(3);
        student.setName("venky");
        student.setAddress("sr nagar");
        
        
//        dao.InsertingValues(student);
        
//        dao.GetDeletedById(1);
        
//        dao.UpdateStudentName(2,"world");
        
//        dao.TruncateTable();
        
      StudentDaoHelper helper=context.getBean("studentHelp",StudentDaoHelper.class);
//      helper.SetUpStudent();
      
      
      List<Student>list=dao.GetAllStudentValues();
      
      helper.PrintStudentValues(list);
        
      System.out.println("******************************");
      
      
      List<Student>s=dao.getPrintASingleRecord(2);
      helper.PrintStudentValues(s);
      
      
//        dao.DropStudentTable();
//        
        
    }
}
