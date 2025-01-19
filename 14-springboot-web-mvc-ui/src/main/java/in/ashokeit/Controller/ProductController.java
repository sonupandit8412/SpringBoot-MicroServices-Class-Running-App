package in.ashokeit.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import in.ashokeit.pojo.Product;

@Controller
public class ProductController {
	
	@GetMapping("/product")
	private ModelAndView getProduct() {
		ModelAndView mv=new ModelAndView();
		
		Product p=new Product();
		p.setId(101);
		p.setName("Sonu Kumar Pandit");
		p.setPrice("500.56");
		
		mv.addObject("product", p);
		mv.setViewName("product-data");
		return mv;
	}

}
