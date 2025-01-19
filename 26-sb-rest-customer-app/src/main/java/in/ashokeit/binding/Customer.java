package in.ashokeit.binding;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class Customer {
	
	private Integer customerId;
	private String customerName;
	private Long customerMob;
	
	
	public Customer() {
		super();
	}


	public Integer getCustomerId() {
		return customerId;
	}


	public void setCustomerId(Integer customerId) {
		this.customerId = customerId;
	}


	public String getCustomerName() {
		return customerName;
	}


	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}


	public Long getCustomerMob() {
		return customerMob;
	}


	public void setCustomerMob(Long customerMob) {
		this.customerMob = customerMob;
	}


	@Override
	public String toString() {
		return "Customer [customerId=" + customerId + ", customerName=" + customerName + ", customerMob=" + customerMob
				+ "]";
	}
	
	

}
