package com.ashokeit.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ashokeit.request.PassangerRequest;
import com.ashokeit.response.TiketResponse;
import com.ashokeit.service.TiketService;
@RestController
public class TiketBookingRestController {
	
	@Autowired
	private TiketService tiketService;

	@PostMapping("/book")
	public TiketResponse bookTiket(@RequestBody PassangerRequest request) {
		
		return tiketService.intiateTiketBookProcess(request);
	}
}
