package com.java.constructor;

public class Address {
	private String village;
	private String city;
	public Address(String village, String city) {
		super();
		this.village = village;
		this.city = city;
	}
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Address [village=" + village + ", city=" + city + "]";
	}
	

}
