package com.nit.service;

import java.io.File;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.nit.entity.EmailDetails;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
@Service
public class EmailServiceImpl implements EmailService{

	@Autowired
	private JavaMailSender javaMailSender;
	
	@Value("${spring.mail.username}")
	private String sender;
	
	@Override
	public String sendSimpleMail(EmailDetails emailDetails) {

        try {
			SimpleMailMessage mailMessage=new SimpleMailMessage();
			mailMessage.setFrom(sender);
			mailMessage.setTo(emailDetails.getRecipient());
			mailMessage.setText(emailDetails.getMessagaeBody());
			mailMessage.setSubject(emailDetails.getSubject());
			
			javaMailSender.send(mailMessage);
			
			return "Mail Send Sucessfully...!!";
		} catch (MailException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return "Error While Sending Mail...!!";
		}
	}

	@Override
	public String sendSimpleMailWithAttechment(EmailDetails emailDetails) {

        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
		MimeMessageHelper mimeMessageHelper;
		
		try {
			mimeMessageHelper=new MimeMessageHelper(mimeMessage);
			mimeMessageHelper.setFrom(sender);
			mimeMessageHelper.setTo(emailDetails.getRecipient());
			mimeMessageHelper.setText(emailDetails.getMessagaeBody());
			mimeMessageHelper.setSubject(emailDetails.getSubject());
			
			FileSystemResource file=new FileSystemResource(new File(emailDetails.getAttachement()));
			mimeMessageHelper.addAttachment(file.getFilename(), file);
			
			javaMailSender.send(mimeMessage);
			return "Mail Send Sucessfully...";
			
		} catch (MessagingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
					return "Error While Sending Mail!!";

		}
        
	}

}
