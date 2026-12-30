package com.java.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="tbl_product")
public class Product {
	
	@Id
	private  long id;
	private String name;
	
	@OneToOne(mappedBy = "product",cascade = CascadeType.ALL)
	private Address address;

	@OneToMany(mappedBy = "product",cascade = CascadeType.ALL)
	private List<Laptop>laptop;
	
	
	
	
	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", address=" + address + ", laptop=" + laptop + "]";
	}

	/**
	 * @param id
	 * @param name
	 * @param address
	 * @param laptop
	 */
	public Product(long id, String name, Address address, List<Laptop> laptop) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
		this.laptop = laptop;
	}

	public List<Laptop> getLaptop() {
		return laptop;
	}

	public void setLaptop(List<Laptop> laptop) {
		this.laptop = laptop;
	}

	/**
	 * @param id
	 * @param name
	 * @param address
	 */
	public Product(long id, String name, Address address) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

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

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}
	


	/**
	 * 
	 */
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	

}
