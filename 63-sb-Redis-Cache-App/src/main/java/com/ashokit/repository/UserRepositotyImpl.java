package com.ashokit.repository;

import java.util.Map;

import org.springframework.data.redis.core.HashOperations;
import org.springframework.stereotype.Repository;

import com.ashokit.model.User;
@Repository
public class UserRepositotyImpl implements UserRepository{
	
	private HashOperations<String, String, User> hashOperations;
	

	public UserRepositotyImpl(HashOperations<String, String, User> hashOperations) {
		this.hashOperations = hashOperations;
	}

	@Override
	public void save(User user) {
		// TODO Auto-generated method stub
		hashOperations.put("USER", user.getId(), user);
	}

	@Override
	public Map<String, User> findAll() {
		// TODO Auto-generated method stub
	return	hashOperations.entries("USER");
		 
	}

	@Override
	public User findById(String id) {
		// TODO Auto-generated method stub
		User user = hashOperations.get("USER", id);
		return user;
	}

	@Override
	public void update(User user) {
		// TODO Auto-generated method stub
		save(user);
	}

	@Override
	public void delete(String id) {
		// TODO Auto-generated method stub
		hashOperations.delete("USER", id);
	}

}
