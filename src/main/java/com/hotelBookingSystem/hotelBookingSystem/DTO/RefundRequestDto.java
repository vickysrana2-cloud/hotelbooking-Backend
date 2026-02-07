package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RefundRequestDto {
    private Long paymentId;
    private String refundReason;
}


