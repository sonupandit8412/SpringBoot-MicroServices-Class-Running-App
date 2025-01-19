package com.ashokit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.service.MultiDbService;

@RestController
public class MultiDbPocController {
	
	@Autowired
	private MultiDbService service;
	
	@GetMapping("/getData/{flag}")
	public Iterable<?> getData(@PathVariable String flag){
		System.out.println("=======================================");
		return service.getEmpData(flag);
	}

}
