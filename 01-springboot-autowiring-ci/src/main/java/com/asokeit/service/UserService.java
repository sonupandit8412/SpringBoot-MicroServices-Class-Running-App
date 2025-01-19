package com.asokeit.service;

import org.springframework.stereotype.Service;

import com.asokeit.dao.UserDao;

@Service
public class UserService {

	
	private UserDao userDao=null;
	
	public UserService(UserDao userDao) {
		this.userDao=userDao;
	}
	
	public void registerUser() {
		boolean isSaved=userDao.saveUder("Sonu Kumar Pandit", "Sonu123@gmail.com", "Sonu2133");
	
	if(isSaved) {
		System.out.println("Record saved........!");
	}
	else {
		System.out.println("Not saved!!");
	} 
	}
}
