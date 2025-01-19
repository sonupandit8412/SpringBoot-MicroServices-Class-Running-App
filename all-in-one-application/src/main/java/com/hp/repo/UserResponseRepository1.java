package com.hp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hp.entity.UserResponse1;

public interface UserResponseRepository1 extends JpaRepository<UserResponse1, Long> {
    // You can define custom methods here if needed
}
