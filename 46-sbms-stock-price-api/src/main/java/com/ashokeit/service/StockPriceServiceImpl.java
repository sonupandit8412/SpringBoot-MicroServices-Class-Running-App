package com.ashokeit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.ashokeit.bibding.StockPriceResponse;
import com.ashokeit.entity.StockPrice;
import com.ashokeit.reposetory.StockPriceReposetory;

@Service
public class StockPriceServiceImpl implements StockPriceService {

	@Autowired
	private Environment env;
	
	@Autowired
	private StockPriceReposetory stockPriceRepo;
	
	@Override
	public StockPriceResponse getStockPrice(String companyName) {

        Double stockPrice= stockPriceRepo.findStockPriceByCompanyName(companyName);
		
        StockPriceResponse response=new StockPriceResponse();
        
        response.setCompanyName(companyName);
        response.setCompanyStockPrice(stockPrice);
        String port = env.getProperty("server.port");
        
        response.setPortNumber(Integer.parseInt(port));
         
		return response;
        		
	}

	public List<StockPrice> getAllResponse() {
		
		return stockPriceRepo.findAll();
	}
}
