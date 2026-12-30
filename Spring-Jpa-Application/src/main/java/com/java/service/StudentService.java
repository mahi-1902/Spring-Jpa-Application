package com.java.service;

import java.util.List;

import com.java.entity.Student;

public interface StudentService {
	
	public void getInsertingValues(Student student);
	
	public List<Student>getInsertingMultipleValues(List<Student>students);
	
	public List<Student>FindAllStudent();

	public void DeletedById(long id);
	
	public void FindByIDPrinting(long id);
	public void GetDeletedAllRecords();
	
	
}
