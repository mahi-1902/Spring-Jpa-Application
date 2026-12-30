package com.java.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tbl_laptop")
public class Laptop {
	
	@Id
	private int id;
	private String brand;
	private double cost;
	
	@ManyToOne
	@JoinColumn(name="product_id")
	private Product product;
	
	
	
	public Product getProduct() {
		return product;
	}
	public void setProduct(Product product) {
		this.product = product;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public double getCost() {
		return cost;
	}
	public void setCost(double cost) {
		this.cost = cost;
	}
	@Override
	public String toString() {
		return "Laptop [id=" + id + ", brand=" + brand + ", cost=" + cost + ", product=" + product + "]";
	}
	
	public Laptop() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
