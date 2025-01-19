package com.ashokeit.rest;

import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.request.PassangerRequest;
import com.ashokeit.response.TiketResponse;

@RestController
public class IrctcRest {
	
	@PostMapping(
			value="/bookticket",
			consumes = {"application/xml",
					    "application/json"},
			
			produces = {"application/xml",
		                "application/json"}
			)
	public ResponseEntity<TiketResponse> bookTicket(@RequestBody PassangerRequest request) {
		//logic to book ticket
		TiketResponse response=new TiketResponse();
		response.setStatus("CONFIRMED");
		response.setPrice(150.23);
		BeanUtils.copyProperties(request, response);
		
		return new ResponseEntity<>(response,HttpStatus.CREATED);
		
	}

}
