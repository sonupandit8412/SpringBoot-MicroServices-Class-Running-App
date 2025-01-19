package com.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.client.GreetClient;

@RestController
public class WelcomeRestController {
	
	@Autowired
	private GreetClient greetClient;
 
	@GetMapping("/welcome")
	public String welcome() {
		String msg="Welcome to Ashoke It....!!!";
		String greetApi = greetClient.invokeGreetApi();
		return greetApi+" "+msg;
	}
}
