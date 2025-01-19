package com.asokeit.dao;

import org.springframework.stereotype.Repository;

@Repository
public class UserDao {
	
	
	public UserDao() {
		System.out.println("UserDao.UserDao()");
	}
	
	
	public boolean saveUder(String name,String email,String password) {
		
		System.out.println("Strong record in database");
		return true;
	}

}
