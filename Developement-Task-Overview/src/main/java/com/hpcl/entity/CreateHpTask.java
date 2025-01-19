package com.hpcl.entity;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name="CREATE_HP_TASK")
public class CreateHpTask {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer ukid;
	
	@Column(name="CREATED_BY_EMP_ID",length = 20) 
	private String empId;
	
	@Column(name="BORD_NAME")
	private String bordName;
	
	@Column(name="WORKSPACE_NAME")
	private String workSpaceName;
	
	@Column(name="FOLDER_NAME")
	private String folderName;
	
	//@CreationTimestamp
	@Column(name="CREATED_DATE_TIME")
	private String createdeDateTime;
	
	//@UpdateTimestamp
	@Column(name="UPDATED_DATE_TIME")
	private String updatedDateTime;

	//@OneToMany(cascade = CascadeType.ALL, fetch=FetchType.LAZY,mappedBy = "createHpEntityTask", orphanRemoval = true)
	@OneToMany(fetch = FetchType.EAGER, mappedBy = "createHpEntityTask", cascade = CascadeType.ALL)
 	@JsonManagedReference
	private List<AddNewTask> addNewEntityTask=new ArrayList<>();
	
	
	public CreateHpTask() {
		super();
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

	public String getBordName() {
		return bordName;
	}

	public void setBordName(String bordName) {
		this.bordName = bordName;
	}

	public String getWorkSpaceName() {
		return workSpaceName;
	}

	public void setWorkSpaceName(String workSpaceName) {
		this.workSpaceName = workSpaceName;
	}

	public String getFolderName() {
		return folderName;
	}

	public void setFolderName(String folderName) {
		this.folderName = folderName;
	}

	public String getCreatedeDateTime() {
		return createdeDateTime;
	}

	public void setCreatedeDateTime(String createdeDateTime) {
		this.createdeDateTime = createdeDateTime;
	}

	public String getUpdatedDateTime() { 
		return updatedDateTime;
	}

	public void setUpdatedDateTime(String updatedDateTime) {
		this.updatedDateTime = updatedDateTime;
	}

	public List<AddNewTask> getAddNewEntityTask() {
		return addNewEntityTask;
	}

	public void setAddNewEntityTask(List<AddNewTask> addNewEntityTask) {
		this.addNewEntityTask = addNewEntityTask;
	}

	@Override
	public String toString() {
		return "CreateHpTask [ukid=" + ukid + ", empId=" + empId + ", bordName=" + bordName + ", workSpaceName="
				+ workSpaceName + ", folderName=" + folderName + ", createdeDateTime=" + createdeDateTime
				+ ", updatedDateTime=" + updatedDateTime + ", addNewEntityTask=" + addNewEntityTask + "]";
	}

	
	
}


