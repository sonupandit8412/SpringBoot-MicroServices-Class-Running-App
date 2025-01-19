package com.ashokit.rest;

 import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class WelcomeRestController {
	
	Logger logger=LoggerFactory.getLogger(WelcomeRestController.class);

	@GetMapping("/welcome")
	public String getWelcome() {
		logger.info("************Welcome Msg Excute Started*************");
		String msg="Welcome to Ashoke It.............!!";
		logger.info("************Welcome Msg Excute Ended*************");
		return msg;
		
	}
}
