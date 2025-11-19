package com.booking.management.dto;

import lombok.Data;

import java.util.List;
import java.util.UUID;

@Data
public class BookingRequest {
    private UUID userId;
    private UUID eventScheduleId;
    private List<String> seats;
    private String paymentMethod;
}
