package in.ashokeit.Controller;

import java.time.LocalDate;
import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class DateController {

	@GetMapping("/date")
	public ModelAndView getDate() {
		ModelAndView mv=new ModelAndView();
		
		Date d=new Date();
		//java 8
		LocalDate ld=LocalDate.now();
		
		mv.addObject("msg", "Today's Date :: "+ld);
		mv.setViewName("index");
		return mv;
	}
}
