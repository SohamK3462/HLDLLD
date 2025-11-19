package com.booking.management.dto;

import com.booking.management.model.BookingStatus;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

@Data
public class BookingResponse {

    private UUID bookingId;
    private BookingStatus status;
    private BigDecimal totalAmount;
    private String paymentUrl;
}
