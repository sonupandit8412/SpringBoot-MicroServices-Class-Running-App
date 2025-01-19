package in.ashokeit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
public class WishMsgController {
	
	@GetMapping("/wish")
	public String wishMsg(Model model) {
		model.addAttribute("msg", "God Blass You.......!!");
		return "index";
	}

}
