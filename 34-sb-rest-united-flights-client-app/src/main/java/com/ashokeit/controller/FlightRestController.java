package com.ashokeit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import com.ashokeit.binding.Flights;
import com.ashokeit.service.FlightService;

@Controller
public class FlightRestController {
	
	@Autowired
	private FlightService service;
	
	@GetMapping("/flights")
	public String getFlight() {
		
		System.out.println("Invoked...!!");
		
		return service.invokeUnitedFlightService();
	}

	@GetMapping("/flightInfo")
	public Flights getFlightInfo() {
		Flights flights = service.invokeFlightService();
		return flights;
		
		
	}
}
