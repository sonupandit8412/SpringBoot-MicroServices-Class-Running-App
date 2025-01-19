package com.techgeeknext.controller;

import com.techgeeknext.model.Employees;
import com.techgeeknext.model.Organization;
import com.techgeeknext.repository.EmployeesRepository;
import com.techgeeknext.repository.OrganizationRepository;
import com.techgeeknext.service.ServiceProvider;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

//@CrossOrigin(origins = "http://localhost:3000") //open for specific port
@CrossOrigin() // open for all ports
@RestController
public class OrganizationController {

    @Autowired
    OrganizationRepository organizationRepository;
    @Autowired
    EmployeesRepository empRepo;
    @Autowired
    private ServiceProvider service;

   
    @PostMapping("/org/assign")
    public ResponseEntity<Organization> assignEmpToOrg(@RequestBody Organization organization) {
        return new ResponseEntity<>(
                organizationRepository.save(organization),
                HttpStatus.CREATED);
    }

    @GetMapping("/all")
    @ResponseBody
    public List<Organization> getAllRecord(){
    	List<Organization> findAll = organizationRepository.findAll();
		return findAll;
    }
    
    @GetMapping("/org/{name}")
    @ResponseBody
    public List<Organization> getById(@PathVariable("name") String name){
    	List<Organization> findByName = organizationRepository.findByName(name);
		return findByName;
    }
    
    
    @GetMapping("/emp")
    public List<Employees> getEmp() {
    	List<Employees> findAll = empRepo.findAll();
		return findAll;
    }
    
    @PutMapping("/orgUpdate")
    public Organization setUpdate(@RequestBody Organization org) {
    	Organization updateOrg = service.updateOrg(org);
		return updateOrg;
    }
    
    @PutMapping("/orgEmp")
    public Employees setEmp(@RequestBody Employees emp) {
    	Employees updateOrg = service.updateEmp(emp);
		return updateOrg;
    }
}
