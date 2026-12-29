package com.java.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Student {// implements //InitializingBean,DisposableBean {

	private int id;
	private String name;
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
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
//	public void init() {
//		
//		System.out.println("this is init method");
//	}
//	
//	public void destroy() {
//		System.out.println("this is destroy method");
////	}
//	@Override
//	public void afterPropertiesSet() throws Exception {
//
//		System.out.println("this is init method");
//	}
//@Override
//public void destroy() throws Exception {
//	// TODO Auto-generated method stub
//	
//	System.out.println("this is destroy bean");
//}
//	
	
}
