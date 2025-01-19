package com.ashokit.service;

import java.io.Serializable;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.ashokit.binding.StockPriceResponse;
import com.ashokit.entity.StockPrice;
import com.ashokit.repository.StockPriceRepository;
@Service
public class StockPriceServiceImpl implements StockPriceService {
	
	@Autowired
	private StockPriceRepository stockPriceRepo;
	
	@Autowired
	private Environment env;

	@Override
	public StockPriceResponse getStockPrice(String companyName) {
		
		Double stockPrice = stockPriceRepo.findStockPriceByCompanyName(companyName);
		
		
		StockPriceResponse response=new StockPriceResponse();
		response.setCompanyName(companyName);
		response.setCompanyStockPrice(stockPrice);
		 
		String port = env.getProperty("server.port");
		response.setPortNumber(Integer.parseInt(port));
		System.out.println("Name : "+response);
		return response;
	}

	
}
