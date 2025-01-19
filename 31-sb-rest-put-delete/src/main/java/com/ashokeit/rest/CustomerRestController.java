package com.ashokeit.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.binding.Customer;

@RestController
public class CustomerRestController {

	@PutMapping(value="/update", consumes = {"application/json"})
	public ResponseEntity<String> updateCustomer(@RequestBody Customer customer){
		
		System.out.println(customer);
		return new ResponseEntity<String>("Updated Sucessfully",HttpStatus.OK);
	}
	
	@DeleteMapping(value="/delete/{cid}")
	public ResponseEntity<String> deleteCus(@PathVariable Integer cid){
		
		System.out.println(cid);
		return new ResponseEntity<String>("Deleted Successfully",HttpStatus.OK);
	}
}
