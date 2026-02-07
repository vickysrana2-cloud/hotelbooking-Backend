package com.hotelBookingSystem.hotelBookingSystem.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;
import com.hotelBookingSystem.hotelBookingSystem.enums.PaymentStatus;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class BookingDetailsResponseDto {

    // Booking
    private Long bookingId;
    private BookingStatus bookingStatus;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private Integer quantity;
    private LocalDateTime bookedAt;

    // Hotel / Room
    private String hotelName;
    private String roomName;

    // Payment
    private PaymentStatus paymentStatus;
    private String paymentReferenceId;
    private Double amountPaid;
}

