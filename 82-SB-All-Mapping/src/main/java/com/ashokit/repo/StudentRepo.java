package com.ashokit.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokit.entity1.Student;
@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{

}
