package com.booking.management.service.impl;

import com.booking.management.dto.BookingRequest;
import com.booking.management.dto.BookingResponse;
import com.booking.management.dto.PaymentConfirmationRequest;
import com.booking.management.model.Booking;
import com.booking.management.model.BookingSeat;
import com.booking.management.model.BookingStatus;
import com.booking.management.repository.BookingRepository;
import com.booking.management.repository.BookingSeatRepository;
import com.booking.management.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.awt.print.Book;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final BookingSeatRepository bookingSeatRepository;

    @Override
    public BookingResponse createBooking(BookingRequest request) {
        Booking booking = new Booking();
        booking.setUserId(request.getUserId());
        booking.setEventScheduleId(request.getEventScheduleId());
        booking.setStatus(BookingStatus.PENDING_PAYMENT);

        // Fake price calc for now: 200 per seat
        BigDecimal totalAmount = BigDecimal.valueOf(request.getSeats().size() * 200);
        booking.setTotalAmount(totalAmount);

        List<BookingSeat> seats = request.getSeats().stream().map(seat -> {
            BookingSeat bs = new BookingSeat();
            bs.setSeatNumber(seat);
            bs.setPrice(BigDecimal.valueOf(200));
            bs.setBooking(booking);
            return bs;
        }).collect(Collectors.toList());

        booking.setSeats(seats);

        Booking saved = bookingRepository.save(booking);

        BookingResponse response = new BookingResponse();
        response.setBookingId(saved.getBookingId());
        response.setStatus(saved.getStatus());
        response.setTotalAmount(saved.getTotalAmount());
        response.setPaymentUrl("https://pay.example.com/session/" + saved.getBookingId());

        return response;
    }

    @Override
    public BookingResponse confirmBooking(UUID bookingId, PaymentConfirmationRequest payment) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (payment.isPaymentSuccess()) {
            booking.setStatus(BookingStatus.CONFIRMED);
        } else {
            booking.setStatus(BookingStatus.FAILED);
        }
        Booking updated = bookingRepository.save(booking);

        BookingResponse response = new BookingResponse();
        response.setBookingId(updated.getBookingId());
        response.setStatus(updated.getStatus());
        response.setTotalAmount(updated.getTotalAmount());

        return response;
    }

    @Override
    public void cancelBooking(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);
    }

    @Override
    public BookingResponse getBooking(UUID bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getBookingId());
        response.setStatus(booking.getStatus());
        response.setTotalAmount(booking.getTotalAmount());
        return response;
    }

    @Override
    public List<BookingResponse> getBookingsByUser(UUID userId) {
        return bookingRepository.findByUserId(userId)
                .stream().map(b -> {
                    BookingResponse res = new BookingResponse();
                    res.setBookingId(b.getBookingId());
                    res.setStatus(b.getStatus());
                    res.setTotalAmount(b.getTotalAmount());
                    return res;
                }).collect(Collectors.toList());
    }
}
