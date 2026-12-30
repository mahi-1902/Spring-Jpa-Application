package com.java.dao;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.java.StudentResultEx;
import com.java.bean.Student;
import com.java.rowmapper.StudentRowMapper;


@Service("studentdao")
public class StudentDaoImp implements StudentDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;

	public JdbcTemplate getJdbcTemplate() {
		return jdbcTemplate;
	}

	public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}
	
	@Override
	public void GetCreateingTable() {
		
		String s="create table student(id int,name varchar(100),address varchar(100))";
		jdbcTemplate.execute(s);
		
		System.out.println("table created successfully");
	}
	
	
	@Override
	public void InsertingValues(Student student) {
		
		
		String s="insert into student values(?,?,?)";
		Object[]o= {
				student.getId(),student.getName(),student.getAddress()
		};
		
	int x=jdbcTemplate.update(s,o);
	
	System.out.println("values inserting successfully................"+x);

		
		
	}
	


	public DataSource getDataSource() {
		
		DataSource dataSource=new DriverManagerDataSource("jdbc:oracle:thin:@localhost:1521:xe","system", "1902");
	
		return dataSource;
	
	}

	@Override
	public void GetDeletedById(int id) {

		String s="delete from student where id=?";
		int x=jdbcTemplate.update(s,id);
		
		System.out.println("value deleted successfully.................."+x);
		
	}

	@Override
	public void UpdateStudentName(int id, String name) {

		
		String s="update student set name=? where id=?";
		
		Object[]ob= {
				name,id
		};
		int x=jdbcTemplate.update(s,ob);
		
		System.out.println("values is updated successfully............"+x);
	}

	@Override
	public void TruncateTable() {

		String s="truncate table student";
		int x=jdbcTemplate.update(s);
		
		System.out.println("delete all rows and columns");
		
	}

	@Override
	public void DropStudentTable() {

		String s="drop table student";
		int x=jdbcTemplate.update(s);
		
		System.out.println("drop the student table");
		
	}
	
	@Override
	public void InsertingMulitpleRecords(List<Student>students) {
		
		String s="insert into student values(?,?,?)";
		List<Object[]>list=new ArrayList<>();
		for(Student student:students) {
			
			Object[]o= {
					student.getId(),student.getName(),student.getAddress()
			           };
			list.add(o);
		}
		
		int []a=jdbcTemplate.batchUpdate(s, list);
		
		System.out.println("values inserting successfully........"+a);
	}

	@Override
	public List<Student> GetAllStudentValues() {

		
		String s="select * from student";
	List<Student>list	=jdbcTemplate.query(s, new StudentRowMapper());
		
		return list;
	}

	@Override
	public List<Student> getPrintASingleRecord(int id) {

		String s="select * from student where id=?";
		
		List<Student>ss=jdbcTemplate.query(s, new StudentResultEx(),id);
		
		return ss;
	}
	

}
