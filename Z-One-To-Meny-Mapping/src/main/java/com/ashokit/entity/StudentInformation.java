package com.ashokit.entity;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

//@Entity
@Table(name = "Student")
public class StudentInformation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int rollno;
	private String name;

 	@OneToMany(cascade = CascadeType.ALL)
	private Set<Address> ob;

	public StudentInformation() {
		super();
	}

	public int getRollno() {
		return rollno;
	}

	public void setRollno(int rollno) {
		this.rollno = rollno;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Set<Address> getOb() {
		return ob;
	}

	public void setOb(Set<Address> ob) {
		this.ob = ob;
	}

	@Override
	public String toString() {
		return "StudentInformation [rollno=" + rollno + ", name=" + name + ", ob=" + ob + "]";
	}
	
	
}