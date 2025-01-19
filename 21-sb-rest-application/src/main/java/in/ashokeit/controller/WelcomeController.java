package in.ashokeit.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

	@GetMapping("/welcome")
	public String getWelcomeMsg() {
		String str="<h1>Welcome to Restful Api in Ashoke It</h1>";
		return str;
		
	}
}
