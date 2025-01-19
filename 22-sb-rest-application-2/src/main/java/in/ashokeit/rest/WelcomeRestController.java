package in.ashokeit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/rest2")
public class WelcomeRestController {
	
	@GetMapping("/welcome")
	public String getGreetMsg() {
		
		return "Welcome in Ashoke it......!!";
	}
	
	@GetMapping("/msg")
	public ResponseEntity<String>  getMsg() {
		String msg="Welcome Message ok....!!";
		return new ResponseEntity<String>(msg,HttpStatus.OK);
	}

}
