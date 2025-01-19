package com.ashokit;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.entity1.Laptop;
import com.ashokit.entity1.Student;
import com.ashokit.repo.LaptopRepo;
import com.ashokit.repo.StudentRepo;

@RestController
public class OneToOneController {
	
	@Autowired
	private StudentRepo studentRepo;
	
	@Autowired
	private LaptopRepo laptopRepo;
	

	@GetMapping("/student")
	@ResponseBody 
	public List<Student> getStudent() {
		List<Student> findAll = studentRepo.findAll();
		System.out.println("Student : "+findAll);
		return findAll;
		
	}
	
	@GetMapping("/laptops")
	@ResponseBody
	public List<Laptop> getAllLaptops(){
		List<Laptop> findAll = laptopRepo.findAll();
		return findAll;
	}

}
