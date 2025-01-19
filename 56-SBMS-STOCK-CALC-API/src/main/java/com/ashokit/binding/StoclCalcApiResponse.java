package com.ashokit.binding;

import lombok.Data;

@Data
public class StoclCalcApiResponse {

	private String companyName;
	private Integer quantity;
	private Integer portNumber;
	private Double totleCost;
	
	public StoclCalcApiResponse() {
		super();
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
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

	public Double getTotleCost() {
		return totleCost;
	}

	public void setTotleCost(Double totleCost) {
		this.totleCost = totleCost;
	}

	@Override
	public String toString() {
		return "StoclCalcApiResponse [companyName=" + companyName + ", quantity=" + quantity + ", portNumber="
				+ portNumber + ", totleCost=" + totleCost + "]";
	}
	
}
