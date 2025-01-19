package com.ashokit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.binding.StoclCalcApiResponse;
import com.ashokit.service.StockCalcService;

@RestController
public class StockCalcRestController {
	
	@Autowired
	private StockCalcService service;

	@GetMapping("/calc/{companyName}/{quantity}")
	public StoclCalcApiResponse getStockCost(@PathVariable String companyName,@PathVariable Integer quantity) {
		StoclCalcApiResponse stockCostes = service.getStockCostes(companyName, quantity);
		return stockCostes;
	}
}
