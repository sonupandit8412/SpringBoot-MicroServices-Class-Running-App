package in.ashokeit.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import in.ashokeit.binding.Customer;

@RestController
public class CustomerRestController {
	
	@GetMapping(value="/customer", produces = {"application/json","application/xml"})
	public Customer getCustomer() {
		Customer c=new Customer();
		c.setCustomerId(101);
		c.setCustomerName("Sonu Kumar Pandit");
		c.setCustomerMob((long) 1256358954);
		
		System.out.println(c);
		
		return c;
	}

}
