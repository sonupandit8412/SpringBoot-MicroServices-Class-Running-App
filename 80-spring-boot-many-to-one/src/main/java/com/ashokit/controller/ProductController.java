package com.ashokit.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ashokit.entity.Category;
import com.ashokit.entity.Product;
import com.ashokit.repo.CategoryRepo;
import com.ashokit.repo.ProductRepo;

@Controller
public class ProductController {
	
	@Autowired
	private CategoryRepo catRepo;
	
	@GetMapping("/cat")
	@ResponseBody
	private String prodect() {
		Product p1=new Product();
		p1.setpId("pid1");
		p1.setProductName("Iphon Max 14 Pro");
		
		Product p2=new Product();
		p2.setpId("pid2");
		p2.setProductName("Vivo Max 14 Pro");
		
		Product p3=new Product();
		p3.setpId("pid3");
		p3.setProductName("Samsunj Max 14 Pro");
		
		Category ct1=new Category();
		ct1.setCid("cid1");
		ct1.setTitle("Electronics");
		
		
		Category ct2=new Category();
		ct2.setCid("cid2");
		ct2.setTitle("Mobile");
		
		List<Product> ctProducts1 = ct1.getProducts();
		ctProducts1.add(p1);
		ctProducts1.add(p2);
		ctProducts1.add(p3);
		
		List<Product> ctProducts2 = ct2.getProducts();
		ctProducts2.add(p1);
		ctProducts2.add(p2);
		
		Category save = catRepo.save(ct1);
		System.out.println(save);
		return "Saved.........!!";
		
		
		
	}
	@GetMapping("/view")
	public Optional<Category>  getById() {
		Optional<Category> findById = catRepo.findById("cid1");
		System.err.println(findById);
		return findById;
	}

}
