package com.java.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tbl_address")
public class Address {

	@Id
	private int id;
	private String village;
	private String city;
	
	
	
	@OneToOne
	@JoinColumn(name="product_id")
	private Product product;
	
	
	


	/**
	 * @param id
	 * @param village
	 * @param city
	 * @param product
	 */
	public Address(int id, String village, String city, Product product) {
		super();
		this.id = id;
		this.village = village;
		this.city = city;
		this.product = product;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getVillage() {
		return village;
	}


	public void setVillage(String village) {
		this.village = village;
	}


	public String getCity() {
		return city;
	}


	public void setCity(String city) {
		this.city = city;
	}


	public Product getProduct() {
		return product;
	}


	public void setProduct(Product product) {
		this.product = product;
	}



	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	
	

}
