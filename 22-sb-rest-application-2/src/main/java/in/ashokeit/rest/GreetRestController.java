package in.ashokeit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest1")
public class GreetRestController {
	
	@GetMapping("/greet")
	public String getGreetMsg() {
		
		return "Good Morning.......!!";
	}
	
	@GetMapping("/wish")
	public String getGreetMsg1() {
		
		return "Good Afternone.......!!";
	}
	@GetMapping
	public String getGreetMsg2() {
		
		return "Good Night.......!!";
	}

}
