package com.ashokit.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.entity.Laptop;
import com.ashokit.entity.Student;
import com.ashokit.repo.StudentRepo;

@RestController
public class StudentLaptopConroller {

	@Autowired
	private StudentRepo sRepo;
	
	@GetMapping("/home")
	@ResponseBody
	private Student saveStudent() {
		
		Student student=new Student();
		student.setStudentId(13);
		student.setStudentName("Monu Kumar");
		student.setAbout("I am Sofware Engineer");
		
		Laptop laptop=new Laptop();
		laptop.setLaptopId(123);
		laptop.setModelNumber("458756");
		laptop.setBrand("HP");
		
		laptop.setStudent(student);
		student.setLaptop(laptop);
		
		Optional<Student> student2 = sRepo.findById(13);
        System.out.println(student2);
		
//		Student save = sRepo.save(student);
		return null;
	}
	
}
