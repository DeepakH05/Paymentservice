package com.dustore.payment_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment {

    private Long id;
    private Long cartId;       // ID from Cart service
    private double amount;
    private String method;     // "Credit Card", "UPI", etc.
    private String status;     // "SUCCESS", "FAILED", "PENDING"
}