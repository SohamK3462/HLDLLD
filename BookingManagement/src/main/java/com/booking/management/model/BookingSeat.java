package com.booking.management.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;


@Entity
@Table(name = "booking_seats")
@Data
public class BookingSeat {

    @Id
    @GeneratedValue
    private UUID bookingSeatId;

    private String seatNumber;

    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id")
    private Booking booking;
}
