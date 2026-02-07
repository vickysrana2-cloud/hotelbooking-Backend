package com.hotelBookingSystem.hotelBookingSystem.payment.verification;

public interface PaymentVerificationService {
    boolean verify(String referenceId, String signature);
}

