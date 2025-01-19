package in.ashokeit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokeit.binding.Product;

@Controller
public class ProductController {
	
	@GetMapping("/loadForm")
	public String loadForm(Model model) {
		Product pObj=new Product();
//		pObj.setProductId(101);
//		pObj.setProductName("Mouse");
//		pObj.setProductPrice(200.36);
		
		model.addAttribute("product", pObj);
		return "index";
	}
	
	@PostMapping("/saveProduct")
	public String handleSaveBtnClick(Product product,Model model) {
		System.out.println(product);
		
		model.addAttribute("msg", "prodect saved successfully.");
		return "dashbord";
	}

}
