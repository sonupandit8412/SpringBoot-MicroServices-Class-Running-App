package in.ashokeit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/user")
public class WelcomeController {
	
	@GetMapping("/welcome")
	public ModelAndView welcome() {
		ModelAndView mv=new ModelAndView();
		mv.addObject("msg", "Welcome in Spring MVC..........!");
		mv.setViewName("index");
		return mv;
	}

	@RequestMapping(value="/greet",method=RequestMethod.GET)
	public ModelAndView greetMsg() {
		ModelAndView mv=new ModelAndView();
		mv.addObject("msg","Good Morning ...........!!");
		mv.setViewName("index");
		return mv;
	}
}
