package com.ashokeit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {
	
	@GetMapping("/greet")
	public String greet() {
		System.err.println("Greet");
		return "Welcome ....!!";
	}

}
