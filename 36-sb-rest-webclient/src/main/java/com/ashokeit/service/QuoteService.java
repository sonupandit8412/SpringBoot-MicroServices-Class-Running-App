package com.ashokeit.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class QuoteService {
	
	public String invokeQuoteApi() {
		String apiUrl="https://quoters.apps.pcfone.io/api/random";
		
		WebClient webClient = WebClient.create();
		//String block = 
		
        webClient.get()
                .uri(apiUrl)
                .retrieve()
                .bodyToMono(String.class)
                .subscribe(QuoteService::handleResponse);
             //   .block();
System.out.println("*******************Request Sent****************"+webClient);
		return "Success";
	}

	public static void getQuote(String quote) {
		// TODO Auto-generated method stub
		System.out.println("quote"+quote);
	}

	public static void handleResponse(String resData) {
		System.out.println("resData"+resData);
	}
}
