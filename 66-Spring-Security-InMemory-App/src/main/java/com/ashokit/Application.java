package com.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		
		BCryptPasswordEncoder bct=new BCryptPasswordEncoder();
		String encode = bct.encode("ssonu@123");
		System.out.println("PASS : "+encode);
		
		System.out.println("66-Spring-security-inmemory");
	}

}
