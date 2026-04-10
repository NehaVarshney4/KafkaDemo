package com.neha.kafka.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.neha.kafka.model.Course;

@Service
public class ConsumerService {
	
	private String message;
	
	@KafkaListener(topics="first-topic", groupId = "first-group")
	public void consume(Course course) {	
		
		message = course + "Got the data from kafka producer";
		System.out.println(message);
	}

	public String getMessage() {
		return message;
	}
	
}

