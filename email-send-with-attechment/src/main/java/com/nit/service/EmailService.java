package com.nit.service;

import com.nit.entity.EmailDetails;

public interface EmailService {
	
	public String sendSimpleMail(EmailDetails emailDetails);
	
	public String sendSimpleMailWithAttechment(EmailDetails emailDetails);

}
