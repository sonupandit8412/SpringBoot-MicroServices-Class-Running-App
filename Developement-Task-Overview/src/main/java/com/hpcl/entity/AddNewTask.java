package com.hpcl.entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;


@Entity
@Table(name="ADD_NEW_TASK")
public class AddNewTask {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer ukid;
	
	@Column(name="ADDED_BY_EMP_ID",length = 20) 
	private String empId;
	
	@Column(name="PROJECT_NAME")
	private String projectName;
	
	@Column(name="START_DATE")
	private String startDate;
	
	@Column(name="END_DATE")
	private String endDate;
	
	@Column(name="STATUS")
	private String status;
	
	@Column(name="PRIORITY")
	private String priority;
	
	@Column(name="OWNER")
	private String owner;
	
	@Column(name="OBSERVER")
	private String observer;
	
	@Column(name="FILE_UPLOAD")
	private String fileUpload;
	
	@Column(name="ADDED_DATE_TIME")
	private String createdeDateTime;
	
	@Column(name="UPDATED_DATE_TIME")
	private String updatedDateTime;
	
	@Column(name="PRIVIOUS_UKID")
	private Integer previousUkid;
	
	 
	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinColumn(name="task_add_task_id")
	@JsonBackReference
	private CreateHpTask createHpEntityTask;
	
	@OneToMany(cascade = CascadeType.ALL,mappedBy = "addNewTask",fetch = FetchType.EAGER)
	@JsonManagedReference
    private List<AddSubTask> addEntitySubTask;
	

	public AddNewTask() {
		super();
	}

	

	public AddNewTask(Integer ukid, String empId, String projectName, String startDate, String endDate, String status,
			String priority, String owner, String observer, String fileUpload, String createdeDateTime,
			String updatedDateTime, CreateHpTask createHpEntityTask) {
		super();
		this.ukid = ukid;
		this.empId = empId;
		this.projectName = projectName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.status = status;
		this.priority = priority;
		this.owner = owner;
		this.observer = observer;
		this.fileUpload = fileUpload;
		this.createdeDateTime = createdeDateTime;
		this.updatedDateTime = updatedDateTime;
		this.createHpEntityTask = createHpEntityTask;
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

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPriority() {
		return priority;
	}

	public void setPriority(String priority) {
		this.priority = priority;
	}

	public String getOwner() {
		return owner;
	}

	public void setOwner(String owner) {
		this.owner = owner;
	}

	public String getObserver() {
		return observer;
	}

	public void setObserver(String observer) {
		this.observer = observer;
	}

	public String getFileUpload() {
		return fileUpload;
	}

	public void setFileUpload(String fileUpload) {
		this.fileUpload = fileUpload;
	}

	public CreateHpTask getCreateHpEntityTask() {
		return createHpEntityTask;
	}

	public void setCreateHpEntityTask(CreateHpTask createHpEntityTask) {
		this.createHpEntityTask = createHpEntityTask;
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



	public List<AddSubTask> getAddEntitySubTask() {
		return addEntitySubTask;
	}



	public void setAddEntitySubTask(List<AddSubTask> addEntitySubTask) {
		this.addEntitySubTask = addEntitySubTask;
	}



	public Integer getPreviousUkid() {
		return previousUkid;
	}



	public void setPreviousUkid(Integer previousUkid) {
		this.previousUkid = previousUkid;
	}



	@Override
	public String toString() {
		return "AddNewTask [ukid=" + ukid + ", empId=" + empId + ", projectName=" + projectName + ", startDate="
				+ startDate + ", endDate=" + endDate + ", status=" + status + ", priority=" + priority + ", owner="
				+ owner + ", observer=" + observer + ", fileUpload=" + fileUpload + ", createdeDateTime="
				+ createdeDateTime + ", updatedDateTime=" + updatedDateTime + ", createHpEntityTask="
				;
	}


 	

}
