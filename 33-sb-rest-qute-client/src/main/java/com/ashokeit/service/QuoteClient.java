package com.ashokeit.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ashokeit.response.QuoteApiResponse;

@Service
public class QuoteClient {
	
	
	public String invokeRandomApi() {
		String apiUrl="https://api.quotable.io/random";
		
		RestTemplate rt=new RestTemplate();
		ResponseEntity<String> entity = rt.getForEntity(apiUrl, String.class);
		int statusCode=entity.getStatusCodeValue();
		
		if(statusCode==200) {
			String body=entity.getBody();
			System.out.println(body);
			return body;
		}
		return null;		
	}
	
	public QuoteApiResponse invokeRandomQuoteApi() {
		String apiUrl="https://api.quotable.io/random";
		
		RestTemplate rt=new RestTemplate();
		ResponseEntity<QuoteApiResponse> entity = rt.getForEntity(apiUrl, QuoteApiResponse.class);
		int statusCode=entity.getStatusCodeValue();
		
		if(statusCode==200) {
			QuoteApiResponse body=entity.getBody();
			System.out.println(body);
			return body;
		}
		return null;		
	}
}

