package com.hotelBookingSystem.hotelBookingSystem.payment.service;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Booking;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Payment;
import com.hotelBookingSystem.hotelBookingSystem.Repository.BookingRepository;
import com.hotelBookingSystem.hotelBookingSystem.Repository.PaymentRepository;
import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;
import com.hotelBookingSystem.hotelBookingSystem.enums.PaymentStatus;
import com.hotelBookingSystem.hotelBookingSystem.exception.PaymentException;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;
import com.hotelBookingSystem.hotelBookingSystem.payment.verification.PaymentVerificationService;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;
    private final PaymentVerificationService paymentVerificationService;

    /**
     * Create payment entry when user initiates payment
     */
    @Transactional
    public Payment initiatePayment(Long bookingId, String paymentMethod) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found")
                );

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new PaymentException("Payment not allowed for this booking");
        }

        // ✅ CHECK IF PAYMENT ALREADY EXISTS
        Optional<Payment> existingPayment =
                paymentRepository.findByBookingId(bookingId);

        if (existingPayment.isPresent()) {
            return existingPayment.get(); // idempotent behavior
        }

        String referenceId = "TXN-" + System.currentTimeMillis();

        Payment payment = Payment.builder()
                .booking(booking)
                .amount(booking.getTotalAmount())
                .currency("USD")
                .paymentMethod(paymentMethod)
                .paymentGateway("RAZORPAY")
                .paymentReferenceId(referenceId)
                .status(PaymentStatus.PENDING)
                .build();

        return paymentRepository.save(payment);
    }


    /**
     * Mark payment success (after gateway verification)
     */
    @Transactional
    public void markPaymentSuccess(String paymentReferenceId, String signature) {

        Payment payment = paymentRepository
                .findByPaymentReferenceId(paymentReferenceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found")
                );

        // ✅ Idempotency
        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            return;
        }

        boolean verified =
                paymentVerificationService.verify(paymentReferenceId, signature);

        if (!verified) {
            throw new PaymentException("Payment verification failed");
        }

        Booking booking = payment.getBooking();

        // ✅ Ownership check FIRST
        String currentUserEmail =
                SecurityContextHolder.getContext()
                        .getAuthentication()
                        .getName();

        if (!booking.getUser().getEmail().equals(currentUserEmail)) {
            throw new AccessDeniedException("Not your booking");
        }

        // ✅ Update states
        payment.setStatus(PaymentStatus.SUCCESS);
        payment.setPaidAt(LocalDateTime.now());

        booking.setStatus(BookingStatus.CONFIRMED);

        paymentRepository.save(payment);
        bookingRepository.save(booking);
    }

    /**
     * Mark payment failure
     */
    @Transactional
    public void markPaymentFailed(String paymentReferenceId) {

        Payment payment = paymentRepository
                .findByPaymentReferenceId(paymentReferenceId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Payment not found")
                );

        // ✅ Idempotency
        if (payment.getStatus() == PaymentStatus.FAILED) {
            return;
        }

        payment.setStatus(PaymentStatus.FAILED);

        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.CANCELLED);

        paymentRepository.save(payment);
        bookingRepository.save(booking);
    }
}
