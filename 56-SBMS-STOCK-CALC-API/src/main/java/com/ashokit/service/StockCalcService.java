package com.ashokit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokit.binding.StockPriceApiResponse;
import com.ashokit.binding.StoclCalcApiResponse;
import com.ashokit.client.StockPriceClient;

@Service
public class StockCalcService {
	
	@Autowired
	private StockPriceClient priceClient;
	
	public StoclCalcApiResponse getStockCostes(String companyName,Integer quantity) {
		StoclCalcApiResponse response=new StoclCalcApiResponse();
		StockPriceApiResponse priceApiResponse = priceClient.invoApiResponse(companyName);
		Double companyStockPrice = priceApiResponse.getCompanyStockPrice();
		System.err.println(companyStockPrice);
		Double totleCost=companyStockPrice * quantity;
		response.setCompanyName(companyName);
		response.setPortNumber(priceApiResponse.getPortNumber());
		response.setQuantity(quantity);
		response.setTotleCost(totleCost);
		System.out.println(response);

		return response;
	}

}
