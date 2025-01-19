package com.ashokit.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

//@Entity
@Table(name = "Address")
public class Address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String cityname;

 	@ManyToOne
 	@JoinColumn(name = "Student_id")
	StudentInformation ob;

	public Address() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCityname() {
		return cityname;
	}

	public void setCityname(String cityname) {
		this.cityname = cityname;
	}

	public StudentInformation getOb() {
		return ob;
	}

	public void setOb(StudentInformation ob) {
		this.ob = ob;
	}

	@Override
	public String toString() {
		return "Address [id=" + id + ", cityname=" + cityname + ", ob=" + ob + "]";
	}
	
	
}