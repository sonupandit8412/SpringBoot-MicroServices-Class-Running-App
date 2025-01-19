package com.ashokeit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserRestController {
	
	@GetMapping("/user/{uid}")
	public String getName(@PathVariable Integer uid) {
		
		if(uid==100) {
			return "Sonu Kumar Pandit";
		}else if(uid==101) {
			return "Rani";
		}else {
			return "User Not Found";
		}
	} 
}
