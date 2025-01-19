package com.asokeit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asokeit.dao.UserDao;
import com.asokeit.util.EmailUtils;
import com.asokeit.util.PwdUtils;

@Service
public class UserService {
	
	private PwdUtils pwdUtils;
	
	private EmailUtils emailUtils;
	
	private UserDao userDao;
	
	private UserService() {
		System.out.println("UserService::Constructor");
	}
		
	@Autowired
	public void setPwdUtils(PwdUtils pwdUtils) {
		this.pwdUtils = pwdUtils;
	}

    @Autowired
	public void setEmailUtils(EmailUtils emailUtils) {
		this.emailUtils = emailUtils;
	}
    
    @Autowired
	public void setUserDao(UserDao userDao) {
		this.userDao = userDao;
	}

	public void registerUser() {
		pwdUtils.sendPwd();
		emailUtils.sendEmail();
		userDao.save();
		
		System.out.println("user record saved.....!");
	}
}
