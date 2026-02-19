package com.acuver.Kafka_Avro.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.acuver.events.OrderCreatedEvent;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderProducer {
	
	private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;
	
	
	public void sendOrderCreatedEvent(OrderCreatedEvent event)
	{
		kafkaTemplate.send("order.created", String.valueOf(event.getOrderId()), event);
		
		System.out.println("Sending the data to kafka:"+ event.toString());
	}
	
	
	
	
	
	
}
