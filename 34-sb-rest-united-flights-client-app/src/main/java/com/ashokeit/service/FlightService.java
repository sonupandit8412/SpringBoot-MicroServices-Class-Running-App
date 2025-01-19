package com.ashokeit.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ashokeit.binding.Flight;
import com.ashokeit.binding.Flights;

@Service
public class FlightService {
	
	public String invokeUnitedFlightService() {
		String endPointUrl="http://mu.mulesoft-training.com/essentials/united/flights/";
	
		RestTemplate rs=new RestTemplate();
		ResponseEntity<String> response = rs.getForEntity(endPointUrl, String.class);
	    String body = response.getBody();
	    
		return body;
	    
	}
	
	public Flights invokeFlightService() {
		String endPointUrl="http://mu.mulesoft-training.com/essentials/united/flights/";
	
		RestTemplate rs=new RestTemplate();
		ResponseEntity<Flights> response = rs.getForEntity(endPointUrl, Flights.class);
	    Flights body = response.getBody();
	    List<Flight> flights = body.getFlights();
	    
	    flights.forEach(flight->System.out.println(flight));
	    
		return body;
	    
	}

}
