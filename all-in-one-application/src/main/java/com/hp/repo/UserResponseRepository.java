package com.hp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.hp.entity.UserResponse;

public interface UserResponseRepository extends JpaRepository<UserResponse, Long> {
}
