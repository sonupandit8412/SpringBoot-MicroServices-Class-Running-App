package com.ashokeit.rest;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.prop.AppProperties;
@RestController
public class WelcomeRestController {
	
	@Autowired
	private AppProperties appProp;

	@GetMapping("/welcome")
	public String welcomeMsg() {
		
		String msg="Welcome to Ashoke it";
		
		return msg;
	}
	
	@GetMapping("/greet")
	public String greetMsg() {
		Map<String, String> msg = appProp.getMessages();
		String greetVal=msg.get("greetMsg");
		return msg.toString();
	}
}
