package com.ashokit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ashokit.entity.Owner;
@Repository
public interface OwnerRepo extends JpaRepository<Owner, Integer>{

}
