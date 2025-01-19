package in.ashokit.rest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokit.rest.WelcomeRestController;

@RestController
public class WelcomeRestController {

	Logger logger=LoggerFactory.getLogger(WelcomeRestController.class);

	public WelcomeRestController() {
 		logger.info("***** WelcomeRestController::Constructor *****");
	}

	@GetMapping("/msg")
	public String welcomeMsg() {
		 logger.info("***** welcomeMsg() execution start *****");
		String msg = "Welcome to Ashok IT - Software Training Institute (HYD) ..!!";
		 logger.info("***** welcomeMsg() execution end *****");
		return msg;
	}
}
