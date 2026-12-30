package com.java.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.java.entity.Student;
import com.java.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	private StudentService service;

	public StudentService getService() {
		return service;
	}
	public void setService(StudentService service) {
		this.service = service;
	}
	
	
	public void GetInsertingValues(Student student) {
		
		service.getInsertingValues(student);
		
	}
	
	public List<Student> GetInsertingMultipleValues(List<Student>students) {
		
	List<Student>list=service.getInsertingMultipleValues(students);
	return list;
	}
	
	
	public List<Student>GetFindAllStudents(){
		
	List<Student>s=service.FindAllStudent();
	
	return s;
	}
	
	public void getDeletedByID(long id) {
		service.DeletedById(id);
		
	}
	
	public void getFindById(long id) {
		service.FindByIDPrinting(id);
	}
	
	public void getDeletedAllRecords() {
		
		service.GetDeletedAllRecords();
	}
	
	
	
	
	
	
	
	
	
	
	
}
