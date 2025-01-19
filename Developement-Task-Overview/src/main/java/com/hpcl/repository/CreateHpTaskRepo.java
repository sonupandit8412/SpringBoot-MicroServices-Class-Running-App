package com.hpcl.repository;

import java.util.List;
import java.util.Set;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.hpcl.entity.CreateHpTask;
@Repository
public interface CreateHpTaskRepo extends JpaRepository<CreateHpTask, Integer>{

	public List<CreateHpTask> findByEmpId(String empId);
	public CreateHpTask findByUkid(Integer ukid);
	
	@Query("SELECT edm FROM CreateHpTask edm WHERE edm.ukid= :ukid")
	public Set<CreateHpTask> findByUkids(Integer ukid);
	
	public CreateHpTask findByUkidAndEmpId(int ukid,String empId);
	
	public CreateHpTask findByUkidAndEmpIdAndBordName(int ukid,String empId,String bordName);
	
}
