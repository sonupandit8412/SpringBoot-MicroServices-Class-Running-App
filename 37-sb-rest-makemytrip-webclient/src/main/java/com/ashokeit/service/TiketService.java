package com.ashokeit.service;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.reactive.function.client.WebClient;

import com.ashokeit.request.PassangerRequest;
import com.ashokeit.response.TiketResponse;

@Service
public class TiketService {
	
	public TiketResponse intiateTiketBookProcess(@RequestBody PassangerRequest requestData) {
		String endPointUrl="http://localhost:8082/bookticket";
		
		WebClient webClient=WebClient.create();
		TiketResponse block = webClient.post()
		                    .uri(endPointUrl)
		                    .contentType(MediaType.APPLICATION_JSON)
		                    .body(requestData,PassangerRequest.class)
		                    .retrieve()
		                    .bodyToMono(TiketResponse.class)
		                    .block();
		return block;
		
		
	}

}
