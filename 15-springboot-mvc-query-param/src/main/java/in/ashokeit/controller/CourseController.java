package in.ashokeit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class CourseController {
	
	@GetMapping("/course")
	@ResponseBody
	public String getCourseDetails(String cname,String trainer) {
		if(cname.equals("SBMS")) {
		String msg=cname+" By "+trainer+" Starting from 23-jun-2021 @6:30am IST";
		System.out.println(cname+" "+trainer);
	    return msg;
		}
		else if(cname.equals("JRTP")) {
			String msg=cname+" By "+trainer+" Starting from 30-jun-2021 @10:30am IST";
			System.out.println(cname+" "+trainer);
		return msg;
		}
		return "Contact Admine Team : 9865999965";
	}

}
