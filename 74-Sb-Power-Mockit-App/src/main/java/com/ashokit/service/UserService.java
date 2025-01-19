package com.ashokit.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.ashokit.dao.UserDao;

public class UserService {

	@Autowired
	private UserDao dao;

	public UserService() {
		super();
	}

	public UserService(UserDao dao) {
		super();
		this.dao = dao;
	}
	
	public String getNameByUserId(Integer id) {
		String findNameById = dao.findNameById(id);
		return findNameById;
	}
	
	public String getEmailByUserId(Integer id) {
		String findEmailById = dao.findEmailById(id);
		return findEmailById;
	}
	
	public void doProcess() {
		System.out.println("doProcess() started");
		pushMdgToKafkaTopic("MSG");
	}
	
	public void pushMdgToKafkaTopic(String msg) {
		System.out.println("Message pushing to kafka...!!");
	}
	
	public String doWork(String msg) {
		String formatMsg = formatMsg("Msg");
		return formatMsg;
	}
	
	private String formatMsg(String msg) {
		return msg.toUpperCase();
		 
	}
}
