package com.booking.management.dto;

import lombok.Data;

@Data
public class PaymentConfirmationRequest {

    private boolean paymentSuccess;
    private String transactionId;
}
