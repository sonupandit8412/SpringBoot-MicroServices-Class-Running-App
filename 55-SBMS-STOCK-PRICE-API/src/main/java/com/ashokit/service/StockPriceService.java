package com.ashokit.service;

import com.ashokit.binding.StockPriceResponse;

public interface StockPriceService {

	public StockPriceResponse getStockPrice(String companyName);
}
