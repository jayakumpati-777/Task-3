package com.acuver.Kafka_Avro.consumer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.acuver.events.OrderCreatedEvent;

@Service
public class OrderConsumer {
	

	@KafkaListener(topics = "order.created", groupId = "order-service-group")
	public void OderCreation(OrderCreatedEvent oce)
	{
		System.out.println("Order received:"+ oce);
	}
	
}
