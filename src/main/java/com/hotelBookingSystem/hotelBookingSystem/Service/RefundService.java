package com.hotelBookingSystem.hotelBookingSystem.Service;


import com.hotelBookingSystem.hotelBookingSystem.Entity.Booking;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Payment;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Refund;
import com.hotelBookingSystem.hotelBookingSystem.Repository.PaymentRepository;
import com.hotelBookingSystem.hotelBookingSystem.Repository.RefundRepository;
import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;
import com.hotelBookingSystem.hotelBookingSystem.enums.PaymentStatus;
import com.hotelBookingSystem.hotelBookingSystem.exception.PaymentException;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;



@Service
@RequiredArgsConstructor
public class RefundService {

    private final RefundRepository refundRepository;
    private final PaymentRepository paymentRepository;

    /**
     * Initiate refund after booking cancellation
     */
    @Transactional
    public Refund initiateRefund(Long paymentId, String reason) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found")
                );

        if (payment.getStatus() != PaymentStatus.SUCCESS) {
            throw new PaymentException("Refund not allowed for this payment");
        }

        Refund refund = Refund.builder()
                .payment(payment)
                .refundAmount(payment.getAmount())
                .refundReason(reason)
                .refundStatus("PROCESSING")
                .build();

        payment.setStatus(PaymentStatus.REFUNDED);

        return refundRepository.save(refund);
    }

    /**
     * Mark refund success
     */
    @Transactional
    public void markRefundSuccess(Long refundId) {

        Refund refund = refundRepository.findById(refundId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Refund not found")
                );

        refund.setRefundStatus("SUCCESS");
        refund.setProcessedAt(LocalDateTime.now());

        Booking booking = refund.getPayment().getBooking();
        booking.setStatus(BookingStatus.CANCELLED);

        refundRepository.save(refund);
    }
}


