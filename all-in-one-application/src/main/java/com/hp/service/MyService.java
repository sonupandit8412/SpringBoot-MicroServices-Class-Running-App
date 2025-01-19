package com.hp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hp.entity.ListResponse;
import com.hp.repo.ListResponseRepo;

@Service
public class MyService {
	
	@Autowired
	private ListResponseRepo repo; 

	public ListResponse saveList(ListResponse res) {
		ListResponse save = repo.save(res);
		return save;
		
	}
}
