package com.ashokit.db1.repo;

import java.io.Serializable;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.ashokit.db1.entity.Employee;
@Repository
public interface EmpRepo1 extends CrudRepository<Employee, Serializable>{

}
