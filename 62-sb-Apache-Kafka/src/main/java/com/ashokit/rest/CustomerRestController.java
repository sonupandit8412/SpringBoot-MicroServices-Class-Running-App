package com.ashokit.rest;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokit.entity.Customer;
import com.ashokit.service.CustomerService;

@RestController
public class CustomerRestController {
	
	@Autowired
	private CustomerService customerService;

	@GetMapping(value = "/getAll", produces = MediaType.APPLICATION_JSON_VALUE)
	public List<Customer> getAll() {
		Customer c1 = new Customer(101, "Sonu Kumar", "Sonu123@gmail.com");
		Customer c2 = new Customer(102, "Ashok Kumar", "Ashoke123@gmail.com");
		Customer c3 = new Customer(103, "Mahesh Kumar", "Mahesh123@gmail.com");
		Customer c4 = new Customer(104, "Geeta Kumari", "Geeta123@gmail.com");
		
		List<Customer> list = new ArrayList<>();
		list.add(c1);
		list.add(c2);
		list.add(c3);
		list.add(c4);
		return list;
	}
	
	@PostMapping(value = "/addCustomer", consumes = {
	        MediaType.APPLICATION_JSON_VALUE,
	        MediaType.APPLICATION_XML_VALUE
	})
	public String addCustomer(@RequestBody List<Customer> customers) {
	    // Log the received customers
	    System.out.println("Received customers: " + customers);
	    
	    customerService.add(customers);
	    return "Customers added successfully";
	}

}
