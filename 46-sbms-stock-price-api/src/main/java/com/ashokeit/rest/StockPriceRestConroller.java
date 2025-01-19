package com.ashokeit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.bibding.StockPriceResponse;
import com.ashokeit.entity.StockPrice;
import com.ashokeit.service.StockPriceService;
import com.ashokeit.service.StockPriceServiceImpl;

@RestController
public class StockPriceRestConroller {

	@Autowired
	private StockPriceService service;
	
	@Autowired
	private StockPriceServiceImpl serviceImp;
	
	@GetMapping("/price/{companyName}")
	public ResponseEntity<StockPriceResponse> getStockPrice(@PathVariable String companyName) {
	    StockPriceResponse response = service.getStockPrice(companyName);
	     
	    System.out.println(response);
	    
		return new ResponseEntity<>(response, HttpStatus.OK);
		
	}
	
	@GetMapping("/list")
	public List<StockPrice> getAll() {
		
		System.out.println(serviceImp.getAllResponse());
		
		return serviceImp.getAllResponse();
	}
}
