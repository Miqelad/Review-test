package com.example.paymentreview.kafka;

import com.example.paymentreview.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class KafkaProducer {

    public void send(String topic, Payment payment) {
        // просто отправка
        System.out.println("Send to kafka: " + payment.getId());
    }
}
