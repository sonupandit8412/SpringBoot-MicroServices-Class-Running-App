package com.ashokit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.db1.entity.Employee;
import com.ashokit.db1.repo.EmpRepo1;
import com.ashokit.db2.repo.EmpRepo2;

@Service
public class MultiDbService {
	
//	@Autowired
//	private CircuitBreaker circuitBreaker;
	
	@Autowired
	private EmpRepo1 repo1;
	
	@Autowired
	private EmpRepo2 repo2;

	public Iterable<?> getEmpData(String flag){
//		System.out.println("Under Main Method :: "+circuitBreaker.getState().name());
		System.out.println("******Called Regular Method*********");
		
		if("fail".equals(flag)) {
			throw new RuntimeException();
		}
		
		Iterable<Employee> db1Data=repo1.findAll();
		return db1Data;
	}
	
	public Iterable<?> fallBackMethodForDb2Data(Throwable t){
//		System.out.println("Under fallBack Method :: "+circuitBreaker.getState().name());
		System.out.println("******Called FallBack Method*********");
		Iterable<com.ashokit.db2.entity.Employee> db1Data=repo2.findAll();
		return db1Data;
	}
}
