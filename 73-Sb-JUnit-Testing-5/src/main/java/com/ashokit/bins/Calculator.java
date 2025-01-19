package com.ashokit.bins;

import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

@Configuration
public class Calculator {
	
	public Integer add(int a,int b) {
		return a+b;
	}

	public Integer multiply(int a,int b) {
		return a*b;
	}
}
