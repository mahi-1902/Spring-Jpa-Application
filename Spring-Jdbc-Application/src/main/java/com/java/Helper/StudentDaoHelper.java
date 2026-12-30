package com.java.Helper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.java.bean.Student;
import com.java.dao.StudentDao;
import com.java.dao.StudentDaoImp;

@Service("studentHelp")
public class StudentDaoHelper {
	
	@Autowired
	private StudentDaoImp dao;
	
	public StudentDaoImp getDao() {
		return dao;
	}
	public void setDao(StudentDaoImp dao) {
		this.dao = dao;
	}




	public void SetUpStudent() {
		
		Student student=new Student();
		student.setId(2);
		student.setName("hema");
		student.setAddress("hyd");
		
		
		Student student1=new Student();
		student1.setId(3);
		student1.setName("hello");
		student1.setAddress("sr nagar");
		
		Student student2=new Student();
		student2.setId(4);
		student2.setName("zayn");
		student2.setAddress("world");
		
		
		
		List<Student>list=new ArrayList<Student>();
		list.add(student);
		list.add(student1);
		list.add(student2);
		
		dao.InsertingMulitpleRecords(list);
		
		
	}
	
	
	public void PrintStudentValues(List<Student>students) {
		
		for(Student student:students) {
			
			System.out.println(student);
		}
	}

}
