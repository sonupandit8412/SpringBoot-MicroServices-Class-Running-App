package com.ashokit.entity1;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
@Entity
@Table(name="LAPTOP")
public class Laptop {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer lapId;
	private String laptopName;
	private String latopNumber;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name="st_id")
	@JsonBackReference
	private Student student;

	public Laptop() {
		super();
	}

	public Integer getLapId() {
		return lapId;
	}

	public void setLapId(Integer lapId) {
		this.lapId = lapId;
	}

	public String getLaptopName() {
		return laptopName;
	}

	public void setLaptopName(String laptopName) {
		this.laptopName = laptopName;
	}

	public String getLatopNumber() {
		return latopNumber;
	}

	public void setLatopNumber(String latopNumber) {
		this.latopNumber = latopNumber;
	}

	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

//	@Override
//	public String toString() {
//		return "Laptop [lapId=" + lapId + ", laptopName=" + laptopName + ", latopNumber=" + latopNumber + ", student="
//				+ student + "]";
//	}
//	
	
}
