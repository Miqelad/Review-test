package com.example.paymentreview.service;

import com.example.paymentreview.dto.PaymentRequest;
import com.example.paymentreview.entity.Payment;
import com.example.paymentreview.kafka.KafkaProducer;
import com.example.paymentreview.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private KafkaProducer kafkaProducer;

    public void process(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setUserId(request.getUserId());
        payment.setAmount(request.getAmount());
        payment.setStatus("NEW");

        paymentRepository.save(payment);

        kafkaProducer.send("payments", payment);

        payment.setStatus("DONE");
        paymentRepository.save(payment);
    }
}
