package com.java.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name="tbl_student",
            uniqueConstraints = @UniqueConstraint(name="Unique_Email_Address",
                                                  columnNames = "Email_address"))
public class Student {
	
	@Id
	@SequenceGenerator(name="student_Sequence",
	                   sequenceName = "student_Sequence",
	                   allocationSize = 1)
	
	@GeneratedValue(strategy = GenerationType.SEQUENCE,
	                generator = "student_Sequence")
	private long id;
	private String name;
	private String address;
	
	@Column(name="Email_address")
	private String email;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", address=" + address + ", email=" + email + "]";
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
