package com.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {
	
	@Autowired
	private Environment env;
	 
	@GetMapping("/welcome")
	public String welcomeMsg() {
		String msg="Welcome to Ashok It.........!!";
		String property = env.getProperty("server.port");
		System.out.println("PORT : "+property);
		return msg+" Server is running on port no "+property;
	} 

}
