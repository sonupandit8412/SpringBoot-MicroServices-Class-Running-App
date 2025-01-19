package com.ashokit.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokit.entity1.Laptop;
@Repository
public interface LaptopRepo extends JpaRepository<Laptop, Integer>{

}
