package com.hp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hp.entity.UserResponse;
import com.hp.entity.UserResponse1;
import com.hp.repo.UserResponseRepository;
import com.hp.repo.UserResponseRepository1;
import com.hp.service.MyService;

@RestController
@RequestMapping("/api/user-responses")
public class UserResponseController {

    @Autowired
    private UserResponseRepository userResponseRepository;
    
    @Autowired
    private UserResponseRepository1 userResponseRepository1;

    @Autowired
    private MyService service;
    
    
    
    
    
    @PostMapping
    public UserResponse saveUserResponse(@RequestBody UserResponse userResponse) {
    	
    	System.out.println(userResponse);
    	
        return userResponse;
    }
    
    @PostMapping("/save-user-response")
    public UserResponse1 saveUserResponse1(@RequestBody UserResponse1 userResponse) {
    	
    	System.out.println(userResponse);
    	
        return userResponse;
    }
}
