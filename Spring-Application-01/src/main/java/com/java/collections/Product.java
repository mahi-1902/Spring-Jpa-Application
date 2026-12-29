package com.java.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Product {
	
	private int id;
	
	private String name;
	private List<String>city;
	private Set<String> mobile;
	private Map<Integer, String>cost_product;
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
	public List<String> getCity() {
		return city;
	}
	public void setCity(List<String> city) {
		this.city = city;
	}
	public Set<String> getMobile() {
		return mobile;
	}
	public void setMobile(Set<String> mobile) {
		this.mobile = mobile;
	}
	public Map<Integer, String> getCost_product() {
		return cost_product;
	}
	public void setCost_product(Map<Integer, String> cost_product) {
		this.cost_product = cost_product;
	}
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", city=" + city + ", mobile=" + mobile + ", cost_product="
				+ cost_product + "]";
	}
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
