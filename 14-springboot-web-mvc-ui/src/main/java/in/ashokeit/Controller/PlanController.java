package in.ashokeit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import in.ashokeit.pojo.Plan;

@Controller
public class PlanController {
	
	@GetMapping("/plan")
	@ResponseBody
	public Plan plan() {
		Plan p=new Plan();
		p.setPid(102);
		p.setPname("Nehal Kumar");
		p.setPstatus("Approved");
		
		
		return p;
		
		
	}

}
