package com.ashokit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ashokit.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, String>{

}
