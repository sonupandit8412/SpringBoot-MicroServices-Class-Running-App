package com.ashokeit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.core.env.Environment;
   
@SpringBootApplication
@EnableDiscoveryClient
public class Application {

	public static void main(String[] args) {
	    SpringApplication app = new SpringApplication(Application.class);
	    Environment env = app.run(args).getEnvironment();
	    System.out.println("Application Name: " + env.getProperty("spring.application.name"));

	}

}
