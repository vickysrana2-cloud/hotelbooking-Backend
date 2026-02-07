package com.hotelBookingSystem.hotelBookingSystem.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Payment;
import com.hotelBookingSystem.hotelBookingSystem.enums.PaymentStatus;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByBookingId(Long bookingId);

    Optional<Payment> findByPaymentReferenceId(String paymentReferenceId);

    List<Payment> findByStatus(PaymentStatus status);
}
