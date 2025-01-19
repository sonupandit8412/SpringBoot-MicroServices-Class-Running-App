package com.ashokeit.binding;

import lombok.Data;

@Data
public class StockCalcApiResponse {

	private String companyName;
	private Double totalCost;
	private Integer quantity;
	private Integer portNumber;
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public Double getTotalCost() {
		return totalCost;
	}
	public void setTotalCost(Double totalCost) {
		this.totalCost = totalCost;
	}
	public Integer getQuantity() {
		return quantity;
	}
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}
	public Integer getPortNumber() {
		return portNumber;
	}
	public void setPortNumber(Integer portNumber) {
		this.portNumber = portNumber;
	}
	@Override
	public String toString() {
		return "StockCalcApiResponse [companyName=" + companyName + ", totalCost=" + totalCost + ", quantity="
				+ quantity + ", portNumber=" + portNumber + "]";
	}
	
	
	
}
