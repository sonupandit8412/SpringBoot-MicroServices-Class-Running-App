package com.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.binding.StockPriceResponse;
import com.ashokit.service.StockPriceService;

@RestController
public class StockPriceRestController {
	
	@Autowired
	private StockPriceService service;

	@GetMapping("/price/{companyName}")
	public ResponseEntity<StockPriceResponse> getStockPrice(@PathVariable("companyName") String companyName){
		StockPriceResponse response = service.getStockPrice(companyName);
		response.setCompanyStockPrice(452.36);
		System.err.println(response);
		return new ResponseEntity<StockPriceResponse>(response,HttpStatus.OK);
		
	}
}
 