package com.ashokeit.response;

public class TiketResponse {
	
	private String dob;
	private String doj;
	private String from;
	private String gender;
	private String name;
	private String to;
	private String train;
	
	private Double price;
	private String status;
	
	
	public TiketResponse() {
		super();
	}


	public String getDob() {
		return dob;
	}


	public void setDob(String dob) {
		this.dob = dob;
	}


	public String getDoj() {
		return doj;
	}


	public void setDoj(String doj) {
		this.doj = doj;
	}


	public String getFrom() {
		return from;
	}


	public void setFrom(String from) {
		this.from = from;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getTo() {
		return to;
	}


	public void setTo(String to) {
		this.to = to;
	}


	public String getTrain() {
		return train;
	}


	public void setTrain(String train) {
		this.train = train;
	}


	public Double getPrice() {
		return price;
	}


	public void setPrice(Double price) {
		this.price = price;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	@Override
	public String toString() {
		return "TiketResponse [dob=" + dob + ", doj=" + doj + ", from=" + from + ", gender=" + gender + ", name=" + name
				+ ", to=" + to + ", train=" + train + ", price=" + price + ", status=" + status + "]";
	}

}
