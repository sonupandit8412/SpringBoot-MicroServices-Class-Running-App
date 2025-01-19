package com.techgeeknext.repository;

import com.techgeeknext.model.Organization;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization, Long> {
	
	public List<Organization> findById(int id);
	
	public List<Organization> findByName(String name);
}
