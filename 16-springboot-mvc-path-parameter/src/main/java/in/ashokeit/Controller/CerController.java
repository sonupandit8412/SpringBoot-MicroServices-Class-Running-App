package in.ashokeit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CerController {
	
	@GetMapping("/price/{carName}")
	@ResponseBody
	private String getCarPrice(@PathVariable String carName) {
		String msg=carName+" price is 7.8 Lakh";
		return msg;		
	}
	
	@GetMapping("/check/{carName}/{location}/{branch}")
	@ResponseBody
	public String checkDtl(@PathVariable String carName,@PathVariable String location,@PathVariable String branch) {
		String msg="In "+location+" "+branch+" Branch "+carName+" Car is available";
		return msg;
	}

}
