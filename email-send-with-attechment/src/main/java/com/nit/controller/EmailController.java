package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nit.entity.EmailDetails;
import com.nit.service.EmailService;

@RestController
public class EmailController {

	@Autowired
	private EmailService emailService;
	
	@PostMapping("/sendMail")
	public String sensMail(@RequestBody EmailDetails emailDetails) {
		
		String sendSimpleMail = emailService.sendSimpleMail(emailDetails);
		
		return sendSimpleMail;
		
	}
	
	public String sendMailWithAttachment(@RequestBody EmailDetails emailDetails) {
		
		String status = emailService.sendSimpleMailWithAttechment(emailDetails);
		return status;
		
	}
}
