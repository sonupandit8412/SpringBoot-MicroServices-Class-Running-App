package com.ashokit.dao;

public class UserDaoImpl implements UserDao{

	@Override
	public String findNameById(Integer id) {
		System.out.println("findNameById() Called");
		return "Johan";
	}

	@Override
	public String findEmailById(Integer id) {
		System.out.println("findByEmailId() Called");
		return "Johan.k@gmail.com";
	}

}
