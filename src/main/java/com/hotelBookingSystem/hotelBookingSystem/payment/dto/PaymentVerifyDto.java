package com.hotelBookingSystem.hotelBookingSystem.payment.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentVerifyDto {

    private String paymentReferenceId;
    private String signature;
}

