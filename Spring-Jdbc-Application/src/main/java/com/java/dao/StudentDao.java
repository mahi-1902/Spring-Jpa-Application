package com.java.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import com.java.bean.Student;

public interface StudentDao {
	
	public void GetCreateingTable();
	public void InsertingValues(Student student) ;
	
	
	public void GetDeletedById(int id);
	
	public void UpdateStudentName(int id,String name);
	
	public void TruncateTable();
	
	public void DropStudentTable();
	
	public void InsertingMulitpleRecords(List<Student>students);
	
	
	public List<Student> GetAllStudentValues();
	
	
	public List<Student>getPrintASingleRecord(int id);
}
