package com.ashokit.repository;

import java.util.Map;

import com.ashokit.model.User;

public interface UserRepository {
	
	void save(User user);
	Map<String, User> findAll();
	User findById(String id);
	void update(User user);
	void delete(String id);

}
