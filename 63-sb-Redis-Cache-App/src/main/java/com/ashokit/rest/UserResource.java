package com.ashokit.rest;

import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.model.User;
import com.ashokit.repository.UserRepository;

@RestController
@RequestMapping("/rest/user")
public class UserResource {
	
	private UserRepository repo;

	public UserResource(UserRepository repo) {
		this.repo = repo;
	}
	
	@PostMapping(value="/add",consumes="application/json")
	public User add(@RequestBody User user) {
		repo.save(user);
		
		return repo.findById(user.getId());
	}
	
	@PutMapping("/update/{id}/{name}")
	public User update(@PathVariable("id") final String id,@PathVariable("name")final String name) {
		repo.update(new User(id,name,1000L));
		return repo.findById(id);
	}
	
	@DeleteMapping("/delete/{id}")
	public Map<String, User> delete(@PathVariable("id") final String id){
		repo.delete(id);
		return all();
	}

	@GetMapping("/all")
	private Map<String, User> all() {
		// TODO Auto-generated method stub
		Map<String, User> findAll=repo.findAll();
		return findAll;
	}

}



















