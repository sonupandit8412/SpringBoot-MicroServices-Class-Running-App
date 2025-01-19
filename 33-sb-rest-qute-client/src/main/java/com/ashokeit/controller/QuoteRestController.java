package com.ashokeit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.response.QuoteApiResponse;
import com.ashokeit.service.QuoteClient;

@RestController
public class QuoteRestController {
	
	@Autowired
	private QuoteClient client;
	
	@GetMapping("/quote")
	public String getClient() {
		String str=client.invokeRandomApi();
		QuoteApiResponse api=client.invokeRandomQuoteApi();
		System.out.println("str"+str);
		return api.toString().toUpperCase();
	}

}
