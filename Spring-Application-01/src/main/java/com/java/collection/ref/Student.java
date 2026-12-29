package com.java.collection.ref;

import java.util.List;
import java.util.Properties;

public class Student {

	private int id;
	private String name;
	
	private Properties p;
	
	public Properties getP() {
		return p;
	}
	public void setP(Properties p) {
		this.p = p;
	}
	private List<Address>address;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public List<Address> getAddress() {
		return address;
	}
	public void setAddress(List<Address> address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", p=" + p + ", address=" + address + "]";
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
