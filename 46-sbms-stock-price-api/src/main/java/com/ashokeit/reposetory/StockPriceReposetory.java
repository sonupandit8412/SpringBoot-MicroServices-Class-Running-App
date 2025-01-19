package com.ashokeit.reposetory;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ashokeit.entity.StockPrice;
@Repository
public interface StockPriceReposetory extends JpaRepository<StockPrice, Serializable>{
	
	@Query("select companyStockPrice from StockPrice where companyName =:companyName")
	public Double findStockPriceByCompanyName(String companyName);

} 
