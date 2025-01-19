package com.ashokeit.binding;

public class Flight {
	
	private String code;
	private Integer price;
	private String origin;
	private String destination;
	private String depratureDate;
	private String planeType;
	private String airlineName;
	private Integer emptySeats;
	
	
	
	public Flight() {
		super();
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public Integer getPrice() {
		return price;
	}
	public void setPrice(Integer price) {
		this.price = price;
	}
	public String getOrigin() {
		return origin;
	}
	public void setOrigin(String origin) {
		this.origin = origin;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getDepratureDate() {
		return depratureDate;
	}
	public void setDepratureDate(String depratureDate) {
		this.depratureDate = depratureDate;
	}
	public String getPlaneType() {
		return planeType;
	}
	public void setPlaneType(String planeType) {
		this.planeType = planeType;
	}
	public String getAirlineName() {
		return airlineName;
	}
	public void setAirlineName(String airlineName) {
		this.airlineName = airlineName;
	}
	public Integer getEmptySeats() {
		return emptySeats;
	}
	public void setEmptySeats(Integer emptySeats) {
		this.emptySeats = emptySeats;
	}
	@Override
	public String toString() {
		return "Flight [code=" + code + ", price=" + price + ", origin=" + origin + ", destination=" + destination
				+ ", depratureDate=" + depratureDate + ", planeType=" + planeType + ", airlineName=" + airlineName
				+ ", emptySeats=" + emptySeats + "]";
	}


	

}
