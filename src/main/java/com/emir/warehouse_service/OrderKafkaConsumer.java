package com.emir.warehouse_service;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class OrderKafkaConsumer {

    @KafkaListener(topics = "orders")
    public void consumeOrder(ConsumerRecord<String, Order> record) {
        log.info(
                "Received order: order={}, key={}, partition={}",
                record.value(),
                record.key(),
                record.partition()
        );
    }
}
