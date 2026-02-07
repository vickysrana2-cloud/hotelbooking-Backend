package com.hotelBookingSystem.hotelBookingSystem.payment.controller;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.DTO.ApiResponse;
import com.hotelBookingSystem.hotelBookingSystem.DTO.PaymentRequestDto;
import com.hotelBookingSystem.hotelBookingSystem.DTO.PaymentResponseDto;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Payment;
import com.hotelBookingSystem.hotelBookingSystem.payment.dto.PaymentVerifyDto;
import com.hotelBookingSystem.hotelBookingSystem.payment.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public PaymentResponseDto pay(@RequestBody PaymentRequestDto dto) {

        Payment payment =
                paymentService.initiatePayment(dto.getBookingId(), dto.getPaymentMethod());

        return PaymentResponseDto.builder()
                .paymentId(payment.getId())
                .paymentReferenceId(payment.getPaymentReferenceId()) // ✅ ADD
                .amount(payment.getAmount())
                .status(payment.getStatus())
                .build();

    }
    
    @PostMapping("/verify")
    public ApiResponse<String> verifyPayment(
            @RequestBody PaymentVerifyDto dto
    ) {
        paymentService.markPaymentSuccess(
                dto.getPaymentReferenceId(),
                dto.getSignature()
        );
        return new ApiResponse<>("Payment successful", null);
    }

}


