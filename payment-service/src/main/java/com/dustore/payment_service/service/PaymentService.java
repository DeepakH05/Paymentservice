package com.dustore.payment_service.service;

import com.dustore.payment_service.model.Payment;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PaymentService {

    private final List<Payment> payments = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Payment createPayment(Payment payment) {
        payment.setId(idCounter.getAndIncrement());
        payment.setStatus("SUCCESS"); // For simplicity, always success
        payments.add(payment);
        return payment;
    }

    public List<Payment> getAllPayments() {
        return payments;
    }

    public Payment getPayment(Long id) {
        return payments.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}