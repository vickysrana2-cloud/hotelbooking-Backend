package com.hotelBookingSystem.hotelBookingSystem.enums;



public enum BookingStatus {
    PENDING,     // Initial state before payment or confirmation
    CONFIRMED,   // Payment successful or approved by admin
    CHECKED_IN,  // Guest has arrived
    CHECKED_OUT, // Guest has departed
    CANCELLED,   // Booking revoked by user or admin
    REFUNDED,    // Payment returned after cancellation
    FAILED       // Payment failed or technical error
}
