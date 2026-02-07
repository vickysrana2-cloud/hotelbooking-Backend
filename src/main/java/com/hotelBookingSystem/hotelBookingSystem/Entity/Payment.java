package com.hotelBookingSystem.hotelBookingSystem.Entity;


import com.hotelBookingSystem.hotelBookingSystem.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String paymentGateway; // e.g., Stripe, PayPal

    private String paymentReferenceId; // Transaction ID from gateway

    @Column(nullable = false)
    private Double amount;

    @Builder.Default
    private String currency = "USD";

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private String paymentMethod; // e.g., CREDIT_CARD, UPI

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "booking_id", nullable = false)
    private Booking booking;

    private LocalDateTime paidAt;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
}
