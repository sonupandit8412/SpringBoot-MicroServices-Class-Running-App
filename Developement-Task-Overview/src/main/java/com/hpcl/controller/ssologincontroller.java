package com.hpcl.controller;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("")
public class ssologincontroller {
	@Value("${CA.APP_ID}")
	private String APPID;
	@Value("${CA.APPKEY}")
	private String APP_KEY;
	@Value("${CA.GOBALKEY}")
	private String GLOBAL_KEY;

	@Value("${CA.SSOURL}")
	private String ssoUrl;

	private String applicationId;
	private String reqTime;
	private String version;
	
	

	

	@GetMapping("/CAlogin")
	public String loginPageSSO(Model model) {
		System.out.println("GLOBAL_KEY=" + GLOBAL_KEY);
		System.out.println("APPID=" + APPID);
		// commenting 35,40,41 lines for login
		applicationId = com.toml.dp.util.AES128Bit.encrypt(APPID, GLOBAL_KEY);
		//appid = com.toml.dp.util.AES128Bit.encrypt("31960000", APP_KEY);
		System.out.println("User Ency : "+applicationId);
		
		// encrypt version and time using app specific key
		// APP_KEY = "1Bfrqwu2pXsAGbO1F2kCIg==";
		System.out.println("APP_KEY=" + APP_KEY);
		DateFormat dateFormat = new SimpleDateFormat("yyyyMMddHHmmss");
		reqTime = com.toml.dp.util.AES128Bit.encrypt(dateFormat.format(Calendar.getInstance().getTime()), APP_KEY);
		version = com.toml.dp.util.AES128Bit.encrypt("1.0", APP_KEY);
		System.out.println("time=" + dateFormat.format(Calendar.getInstance().getTime()));
		System.out.println("ssoUrl=" + ssoUrl);
		model.addAttribute("ssoUrl", ssoUrl);
		model.addAttribute("appid", applicationId);
		model.addAttribute("reqTime", reqTime);
		model.addAttribute("version", version);
		
		
		return "SSOLogin";
	}

	
}