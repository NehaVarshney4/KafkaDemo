package com.neha.kafka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.neha.kafka.model.Course;

@Service
public class ProducerService {
	
	@Autowired
	private KafkaTemplate<String, Course> kafkaTemplate;
	
	public String sendMessage(Course course) {
		
		kafkaTemplate.send("first-topic", "course", course);
		
		return "Course Message Sent to Kafka Server";
	}

}
