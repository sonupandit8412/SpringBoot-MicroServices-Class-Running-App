package com.ashokeit.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

import com.ashokeit.request.PassangerRequest;
import com.ashokeit.response.TiketResponse;

@Service
public class TiketService {
	
	public TiketResponse intiateTiketBookProcess(@RequestBody PassangerRequest requestData) {
		String endPointUrl="http://localhost:8082/bookticket";
		
		HttpHeaders headers=new HttpHeaders();
		headers.set("Contant-type", "application/json");
		headers.set("Accept", "application/json");
		
		HttpEntity<PassangerRequest> request=new HttpEntity<>(requestData,headers);
		
		
		RestTemplate rt=new RestTemplate();
		//ResponseEntity<TiketResponse> forEntity = rt.postForEntity(endPointUrl, requestData,TiketResponse.class);
//		ResponseEntity<TiketResponse> forEntity = rt.postForEntity(endPointUrl, request,TiketResponse.class);

		//rt.getForObject(endPointUrl, null, null);
		ResponseEntity<TiketResponse> forEntity = rt.exchange(endPointUrl, HttpMethod.POST, request,  TiketResponse.class);
		
		TiketResponse body = forEntity.getBody();
		
		return body;
		
	}

}
