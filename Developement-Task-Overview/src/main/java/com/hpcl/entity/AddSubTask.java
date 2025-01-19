package com.hpcl.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
@Table(name="ADD_SUB_TASK")
public class AddSubTask {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer ukid;
	
	@Column(name="SUB_BY_EMP_ID",length = 20) 
	private String empId;
	
	@Column(name="SUB_TASK_NAME")
	private String name;
	
	@Column(name="ASSINEE")
	private String assignee;
	
	@Column(name="DUE_DATE")
	private String dueDate;
	
	@Column(name="PRIORITY")
	private String priority;
	
	@Column(name="ADDED_DATE")
	private String addedDate;
	
	@Column(name="LAST_UPDATED_DATE")
	private String updatedDate;
	
	@Column(name="PROJECT_NAME")
	private String projectName;
	
	@Column(name="PRIVIOUS_UKID")
	private Integer previusUkid;
	
	@ManyToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	@JoinColumn(name="add_sub_task_id")
	@JsonBackReference
	private AddNewTask addNewTask;

	public AddSubTask() {
		super();
	}

	public AddSubTask(Integer ukid, String empId, String name, String assignee, String dueDate, String priority,
			String addedDate, String updatedDate, AddNewTask addNewTask) {
		super();
		this.ukid = ukid;
		this.empId = empId;
		this.name = name;
		this.assignee = assignee;
		this.dueDate = dueDate;
		this.priority = priority;
		this.addedDate = addedDate;
		this.updatedDate = updatedDate;
		this.addNewTask = addNewTask;
	}

	public Integer getUkid() {
		return ukid;
	}

	public void setUkid(Integer ukid) {
		this.ukid = ukid;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAssignee() {
		return assignee;
	}

	public void setAssignee(String assignee) {
		this.assignee = assignee;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getAddedDate() {
		return addedDate;
	}

	public void setAddedDate(String addedDate) {
		this.addedDate = addedDate;
	}

	public String getUpdatedDate() {
		return updatedDate;
	}

	public void setUpdatedDate(String updatedDate) {
		this.updatedDate = updatedDate;
	}

	public AddNewTask getAddNewTask() {
		return addNewTask;
	}

	public void setAddNewTask(AddNewTask addNewTask) {
		this.addNewTask = addNewTask;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public Integer getPreviusUkid() {
		return previusUkid;
	}

	public void setPreviusUkid(Integer previusUkid) {
		this.previusUkid = previusUkid;
	}

	@Override
	public String toString() {
		return "AddSubTask [ukid=" + ukid + ", empId=" + empId + ", name=" + name + ", assignee=" + assignee
				+ ", dueDate=" + dueDate + ", priority=" + priority + ", addedDate=" + addedDate + ", updatedDate="
				+ updatedDate + ", addNewTask=" + addNewTask + "]";
	}
	
	
	

}
