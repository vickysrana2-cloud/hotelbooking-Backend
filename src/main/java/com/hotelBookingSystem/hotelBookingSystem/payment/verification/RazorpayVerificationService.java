package com.hotelBookingSystem.hotelBookingSystem.payment.verification;

import org.springframework.stereotype.Service;



@Service
public class RazorpayVerificationService
        implements PaymentVerificationService {

    @Override
    public boolean verify(String paymentReferenceId, String signature) {
        // Later: Razorpay SDK verification
        return true; // dummy for now
    }
}

