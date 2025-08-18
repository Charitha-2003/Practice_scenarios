package com.smartcity.notificationservice.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class DelayConsumer {
    @KafkaListener(topics = "vehicle.delay-detected.v1")
    public void onDelay(Map<String, Object> event){
        // TODO: match subscriptions and push to outbox table
        System.out.println("Delay event: " + event);
    }
}
