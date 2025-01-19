package com.ashokit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.entity.Owner;
import com.ashokit.repository.OwnerRepo;

@RestController
public class OwnerController {
	
	@Autowired
	private OwnerRepo ownerRepo;
	
	@PostMapping("/saveOwner")
	public Owner saveOwner(@RequestBody Owner owner) {
		System.out.println("Owner Saved Called.........!!");
		Owner save = ownerRepo.save(owner);
		System.out.println("Owner Saved..........!! "+save);
		return save;
	}
	
	@GetMapping("/getOwner/{id}")
	public Optional<Owner> getOwner(@PathVariable(name="id") String id) {
		System.out.println("Owner Get Called**********");
		Optional<Owner> findById = ownerRepo.findById(Integer.valueOf(id));
		System.out.println("Fatch : "+findById);
		return findById;
	}

}
