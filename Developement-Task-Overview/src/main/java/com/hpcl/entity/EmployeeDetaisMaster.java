package com.hpcl.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Entity
@Table(name="emp_master")
public class EmployeeDetaisMaster {

	@Id
	@Column(name="emp_no_erp")//emp_no
	private String empId;
	
	@Column(name="emp_name")
	private String empName;
	
	@Column(name="emp_birth_date")
	private String dateOfBirth;
	
	@Column(name="emp_date_joined")
	private String dataOfJoining;
	
	@Column(name="emp_sex_code")
	private String sex;
	
	@Column(name="emp_pos_title")
	private String designation;
	
	@Column(name="streamcd_desc")
	private String department;
	
	@Column(name="email_id")
	private String emailId;
	
	@Column(name="mgt_nmgt")
	private String management;
	
	@Column(name="zone_desc")
	private String location;
	
	
	public EmployeeDetaisMaster() {
		super();
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getDateOfBirth() {
		return dateOfBirth;
	}

	public void setDateOfBirth(String dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public String getDataOfJoining() {
		return dataOfJoining;
	}

	public void setDataOfJoining(String dataOfJoining) {
		this.dataOfJoining = dataOfJoining;
	}

	public String getSex() {
		return sex;
	}

	public void setSex(String sex) {
		this.sex = sex;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getManagement() {
		return management;
	}

	public void setManagement(String management) {
		this.management = management;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return "EmployeeDetaisMaster [empId=" + empId + ", empName=" + empName + ", dateOfBirth=" + dateOfBirth
				+ ", dataOfJoining=" + dataOfJoining + ", sex=" + sex + ", designation=" + designation + ", department="
				+ department + ", emailId=" + emailId + ", management=" + management + ", location=" + location + "]";
	}

	
	
}
