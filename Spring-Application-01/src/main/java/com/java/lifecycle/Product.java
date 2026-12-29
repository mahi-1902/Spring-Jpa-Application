package com.java.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Product {
	private int pid;
	private String pname;
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	@Override
	public String toString() {
		return "Product [pid=" + pid + ", pname=" + pname + "]";
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	@PostConstruct
	public  void start() {
		
		System.out.println("this is init method()");
	}
	
	@PreDestroy
	public void end() {
		
		System.out.println("this is destroy method()");
	}

}
