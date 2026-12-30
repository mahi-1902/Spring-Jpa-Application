package com.java.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.java.entity.Student;
import com.java.repo.StudentRepo;

@Service
public class StudentServiceIMp implements StudentService {
	
	@Autowired
	private StudentRepo repo;

	public StudentRepo getRepo() {
		return repo;
	}

	public void setRepo(StudentRepo repo) {
		this.repo = repo;
	}

	@Override
	public void getInsertingValues(Student student) {
	
		repo.save(student);
	}

	@Override
	public List<Student> getInsertingMultipleValues(List<Student> students) {
		return repo.saveAll(students);
	}

	@Override
	public List<Student> FindAllStudent() {
		return repo.findAll();
	}

	@Override
	public void DeletedById(long id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
		
	}

	@Override
	public void FindByIDPrinting(long id) {
		// TODO Auto-generated method stub
		
	Optional<Student>op	=repo.findById(id);
	
	System.out.println(op);
		
	}

	@Override
	public void GetDeletedAllRecords() {

		
		repo.deleteAll();
	}
	
	
	
	
	

}
