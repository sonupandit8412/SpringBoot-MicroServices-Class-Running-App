package in.ashokeit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseRestController {
	
	@GetMapping("/course/{cname}/trainer/{tname}")
	public String getCourse(@PathVariable String cname,@PathVariable String tname) {
		
		String msg=cname+" By "+tname+" Starting from 15 julay 2023";
		
		return msg;
	}

}
