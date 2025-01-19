package com.ashokeit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.client.GreeClient;

@RestController
public class WelcomeRestController {
	
	@Autowired
	private GreeClient greeClient;
	
	@GetMapping("/welcome")
	public String welcome() {
		
		String msg="Welcome to ashoke it....!!";
		
		String greetApi = greeClient.invokeGreetApi();
		System.out.println("Welcome");
		return greetApi+" "+msg;
	}

}
