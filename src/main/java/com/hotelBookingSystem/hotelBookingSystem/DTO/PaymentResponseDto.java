package com.hotelBookingSystem.hotelBookingSystem.DTO;

import java.time.LocalDateTime;

import com.hotelBookingSystem.hotelBookingSystem.enums.PaymentStatus;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class PaymentResponseDto {
    private Long paymentId;
    private Double amount;
    private String paymentReferenceId; // ✅ ADD THIS
    private PaymentStatus status;
    private LocalDateTime paidAt;
}

