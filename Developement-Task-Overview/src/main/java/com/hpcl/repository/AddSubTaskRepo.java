package com.hpcl.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hpcl.entity.AddSubTask;
@Repository
public interface AddSubTaskRepo extends JpaRepository<AddSubTask, Integer>{

	public  List<AddSubTask> findByEmpId(String empId);
	
	
	public  List<AddSubTask> findByAssignee(String empId);
}
