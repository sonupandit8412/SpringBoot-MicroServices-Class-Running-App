package com.hp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {

	@GetMapping("/home")
	public String home() {
		return "index";
	}
	
	@GetMapping("/questions")
	public String questions() {
		return "questions";
	}
	
	@GetMapping("/chat")
	public String chat() {
		return "chat";
	}
}
