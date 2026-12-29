package com.java.util.Schema;

import java.util.List;

public class Student {
	private int id;
	private String name;
	private List<String>friends;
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
	public List<String> getFriends() {
		return friends;
	}
	public void setFriends(List<String> friends) {
		this.friends = friends;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", friends=" + friends + "]";
	}
	public Student() {
		super();
	}
	

}
