package com.ashokeit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.service.QuoteService;

@RestController
public class QuoteRestController {

	@Autowired
	private QuoteService service;
	
	@GetMapping("/random")
//	@ResponseBody
	public String getRendomQuote() {
		 service.invokeQuoteApi();
		 
		return "Success";
		
	}
}
