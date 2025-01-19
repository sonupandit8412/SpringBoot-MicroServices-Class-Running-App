package com.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.ashokit.entity.Customer;
import com.ashokit.util.KafkaConstants;

@Service("customerService")
public class CustomerService {

	@Autowired
	private KafkaTemplate< String, Customer> kafkaTemplate;
	
	public String add(List<Customer> customers) {
		if(!customers.isEmpty()) {
		for(Customer c : customers) {
			kafkaTemplate.send(KafkaConstants.TOPIC,c);
			System.out.println("**********Message Published To Kafka Topic ************");
		}
		}
		return "Customer Record Added To Kafka Queue Successfully";
	}
	
	@KafkaListener(topics=KafkaConstants.TOPIC, groupId=KafkaConstants.GROUP_ID)
	public Customer listener(Customer c) {
		System.out.println("Message Recived From Kafka Topic :: "+c);
		return c;
	}
}
