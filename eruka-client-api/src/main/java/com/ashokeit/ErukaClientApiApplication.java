package com.ashokeit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ErukaClientApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ErukaClientApiApplication.class, args);
		System.out.println("ErukaClientApiApplication.class");
	}

}
