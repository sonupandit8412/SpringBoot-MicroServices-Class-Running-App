package com.techgeeknext.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techgeeknext.model.Employees;
import com.techgeeknext.model.Organization;
import com.techgeeknext.repository.EmployeesRepository;
import com.techgeeknext.repository.LaborRepository;
import com.techgeeknext.repository.OrganizationRepository;

@Service
public class ServiceProvider {
	@Autowired
	private OrganizationRepository orgRepo;
	@Autowired
	private EmployeesRepository empRepo;
	@Autowired
	private LaborRepository laborRepo;
	
	public Organization updateOrg(Organization org) {
		Optional<Organization> o = orgRepo.findById(org.getId());
		if(o.isPresent()) {
			long id = org.getId();
			Organization one = orgRepo.getOne(id);
			one.setId(org.getId());
			one.setName(org.getName());
			return orgRepo.save(one);
		}
		return org;
	}
	
	public Employees updateEmp(Employees emp) {
		Optional<Employees> o = empRepo.findById(emp.getId());
		if(o.isPresent()) {
			long id = emp.getId();
			Employees one = empRepo.getOne(id);
			one.setId(emp.getId());
			one.setName(emp.getName());
			return empRepo.save(one);
		}
		return emp;
	}

}
