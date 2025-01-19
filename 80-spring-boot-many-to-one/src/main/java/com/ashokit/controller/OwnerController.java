package com.ashokit.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ashokit.entity.Blog;
import com.ashokit.entity.Owner;
import com.ashokit.repo.BlogRepo;
import com.ashokit.repo.OwnerRepo;

@Controller
public class OwnerController {
	
	@Autowired
	private BlogRepo blogRepo;
	
	@Autowired
	private OwnerRepo ownerRepo;

	@PostMapping("/saveOwner")
	@ResponseBody
	public Owner saveOwner(@RequestBody Owner owner) {
		Owner save = ownerRepo.save(owner);
		return save;
	}
	
	@PostMapping("/saveBlog")
	@ResponseBody
    public String saveBlog(@RequestParam(name = "id") String id,@RequestBody List<Blog> blogs) {
        System.out.println("Blog save called...");
	
        Owner ownerTemp = ownerRepo.getById(Integer.valueOf(id));
        Optional<Owner> findById = ownerRepo.findById(Integer.parseInt(id));
        
        
System.err.println(findById.get().getId());
        ownerTemp.setBlog(blogs);

        ownerRepo.save(ownerTemp);

        System.out.println("Saved!!!");
        return ownerTemp.toString();
    }
}
