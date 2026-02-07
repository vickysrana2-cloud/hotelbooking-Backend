package com.hotelBookingSystem.hotelBookingSystem.Scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Booking;
import com.hotelBookingSystem.hotelBookingSystem.Repository.BookingRepository;
import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookingCleanupScheduler {

    private final BookingRepository bookingRepository;

    // every 5 minutes
    @Scheduled(fixedRate = 5 * 60 * 1000)
    @Transactional
    public void cancelExpiredBookings() {

        LocalDateTime cutoffTime =
                LocalDateTime.now().minusMinutes(15); // ⏰ 15 min rule

        List<Booking> expiredBookings =
                bookingRepository.findByStatusAndCreatedAtBefore(
                        BookingStatus.PENDING,
                        cutoffTime
                );

        for (Booking booking : expiredBookings) {
            booking.setStatus(BookingStatus.CANCELLED);
            // inventory auto release by logic
        }
    }
}
