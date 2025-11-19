package com.booking.management.service;

import com.booking.management.dto.BookingRequest;
import com.booking.management.dto.BookingResponse;
import com.booking.management.dto.PaymentConfirmationRequest;

import java.util.List;
import java.util.UUID;

public interface BookingService {

    BookingResponse createBooking(BookingRequest request);
    BookingResponse confirmBooking(UUID bookingId, PaymentConfirmationRequest payment);
    void cancelBooking(UUID bookingId);
    BookingResponse getBooking(UUID bookingId);
    List<BookingResponse> getBookingsByUser(UUID userId);
}
