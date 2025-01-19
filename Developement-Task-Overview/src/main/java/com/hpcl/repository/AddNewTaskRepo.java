package com.hpcl.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hpcl.entity.AddNewTask;

 @Repository
public interface AddNewTaskRepo extends JpaRepository<AddNewTask, Integer>{

	public  List<AddNewTask> findByEmpId(String empId);

	public AddNewTask findByUkid(int ukid);/* AndEmpId,String empId */
	 
	 @Query("SELECT a FROM AddNewTask a where empId='31947260'")
	 List<AddNewTask> findAllGroupByProjectName();
	 
	 public  List<AddNewTask> findByUkidAndProjectName(Integer ukid,String projectName);

}
