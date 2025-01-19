package com.ashokeit.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ashokeit.binding.StockCalcApiResponse;
import com.ashokeit.binding.StockPriceApiResponse;
import com.ashokeit.client.StockPriceClient;
@Service
public class StockCalcService {

	@Autowired
	private StockPriceClient priceClient;
	
	public StockCalcApiResponse getStocksCost(String companyName,Integer quantity) {
		
		StockCalcApiResponse response=new StockCalcApiResponse();
		
		//access STOCK-PRICE-API with company name
		StockPriceApiResponse priceApiResponse = priceClient.invokeStockPriceApi(companyName);
		Double companyStockPrice = priceApiResponse.getCompanyStockPrice();
		
		
		//Calculate total stock cost
		Double totalcost=companyStockPrice * quantity;
		
		response.setCompanyName(companyName);
		response.setPortNumber(priceApiResponse.getPortNumber());
		response.setQuantity(quantity);
		response.setTotalCost(totalcost);
		
		return response;
		
	}
}
