package com.hpcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hpcl.entity.EmployeeDetaisMaster;
@Repository
public interface EmployeeDetaisMasterRepo extends JpaRepository<EmployeeDetaisMaster, String>{

}
