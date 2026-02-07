package com.hotelBookingSystem.hotelBookingSystem.Repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Booking;
import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByHotelId(Long hotelId);

    List<Booking> findByStatus(BookingStatus status);
    
    List<Booking> findByStatusAndCreatedAtBefore(
            BookingStatus status,
            LocalDateTime time
    );


    boolean existsByHotelIdAndCheckInDateLessThanEqualAndCheckOutDateGreaterThanEqual(
            Long hotelId,
            LocalDate checkOut,
            LocalDate checkIn
    );
}
