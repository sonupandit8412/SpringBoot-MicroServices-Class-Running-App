package in.ashokeit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokeit.binding.Student;
import in.ashokeit.repository.StudentReposetory;
import in.ashokeit.service.StudentService;

@Controller
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@Autowired
	private StudentReposetory studentRepo;

	@GetMapping("/loadForm")
	public String lodRegForm(Model model) {
		
		model.addAttribute("genders", service.getGender());
		model.addAttribute("courses", service.getCourses());
		model.addAttribute("timings", service.getTimes());
		
		Student sobj=new Student();
		model.addAttribute("student", sobj);
		
		return "index";
	}
	
	@PostMapping("/saveStudent")
	public String handleRegBac(Model model,Student student) {
		System.out.println(student);
		
		model.addAttribute("msg", "Student Registerd sucessfully...!");
		
		return "dashbord";
	}
}
