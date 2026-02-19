package com.acuver.Kafka_Avro.controller;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.acuver.Kafka_Avro.consumer.OrderConsumer;
import com.acuver.Kafka_Avro.producer.OrderProducer;
import com.acuver.events.OrderCreatedEvent;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
	
	private final OrderProducer pd;
	
	private final List<OrderCreatedEvent> ordList=new ArrayList<OrderCreatedEvent>();
	
	@PostMapping("/create")
	public void sendOrderEvent(@RequestBody OrderRequest oce) {
		
		OrderCreatedEvent oc = OrderCreatedEvent.newBuilder().setCustomerId(oce.getCustomerId())
				.setOrderId(oce.getOrderId()).setAmount(oce.getAmount()).build();
		
		pd.sendOrderCreatedEvent(oc);
		
		ordList.add(oc);
		System.out.println("Order created "+oc);
		
		
		
	}
	
	@GetMapping
	public String getOrders()
	{
		return "Order created"+ordList; 
	}
	
	/*
	 * @GetMapping public List<OrderRequest> orderList() {
	 * 
	 * return ordList.stream().map( obj -> new
	 * OrderRequest(String.valueOf(obj.getOrderId()),String.valueOf(obj.
	 * getCustomerId()),obj.getAmount()) ).collect(Collectors.toList()); }
	 */
	
	
	
	
	
	

	
}
