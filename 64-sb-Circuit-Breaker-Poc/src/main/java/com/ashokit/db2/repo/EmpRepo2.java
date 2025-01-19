package com.ashokit.db2.repo;

import java.io.Serializable;

import org.springframework.data.repository.CrudRepository;

import com.ashokit.db2.entity.Employee;

import jakarta.persistence.Entity;
@Entity
public interface EmpRepo2 extends CrudRepository<Employee, Serializable>{

}
