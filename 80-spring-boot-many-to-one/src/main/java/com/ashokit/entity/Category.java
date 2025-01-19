package com.ashokit.entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="jpa_category") 
public class Category {
	@Id
	private String cid;
	private String title;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private List<Product> products=new ArrayList<>();
	
	public Category() {
		super();
	}

	public Category(String cid, String title) {
		super();
		this.cid = cid;
		this.title = title;
	}

	public String getCid() {
		return cid;
	}

	public void setCid(String cid) {
		this.cid = cid;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public List<Product> getProducts() {
		return products;
	}

	public void setProducts(List<Product> products) {
		this.products = products;
	}

	@Override
	public String toString() {
		return "Category [cid=" + cid + ", title=" + title + "]";
	}

	
}
