package com.asokeit.dao;

import org.springframework.stereotype.Repository;

@Repository
public class UserDao {

	public UserDao() {
		System.out.println("UserDao::Constructor");
	}
	
	public void save() {
		System.out.println("My record save successfully..");
	}
}
