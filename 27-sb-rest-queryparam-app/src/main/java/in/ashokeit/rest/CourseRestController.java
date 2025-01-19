package in.ashokeit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class CourseRestController {
	
	@GetMapping(value="/courses", produces = "text/plain")
	public String getCourses(@RequestParam(value="name",defaultValue = "SBMS") String name) {
		
		String msg="";
		
		if("SBMS".equals(name)) {
			msg="new Batch of SBMS will be start @8:30 am IST";
		}
		else if("JRTP".equals(name)) {
			msg="new Batch of JRTP will be start @10:30 am IST";
		}
		else if("AWS".equals(name)) {
			msg="new Batch of AWS will be start @7:30 PM IST";
		}
		else {
			msg="please visite AshokeIt website www.ashokeIt.com";
		}
		return msg;
	}
	
	@GetMapping(value="/fee")
	public String getCoursesFee(@RequestParam("cname") String cname,@RequestParam("tname") String tname) {
		String msg=cname+" by "+tname+" in 5000 inner only";
		return msg;
	}

}
