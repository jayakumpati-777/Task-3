package com.acuver.Kafka_Avro.controller;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequest {

    private String orderId;
    private String customerId;
    private double amount;
}
