package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class PaymentRequestDto {
    private Long bookingId;
    private String paymentMethod;
    private String paymentGateway;
}

