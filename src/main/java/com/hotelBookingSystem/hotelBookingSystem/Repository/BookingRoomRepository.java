package com.hotelBookingSystem.hotelBookingSystem.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.BookingRoom;
import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;

@Repository
public interface BookingRoomRepository extends JpaRepository<BookingRoom, Long> {

//    List<BookingRoom> findByBookingId(Long bookingId);

    List<BookingRoom> findByRoomId(Long roomId);

    Optional<BookingRoom> findByBookingId(Long bookingId);

    
    Integer countByRoomIdAndBooking_StatusNotAndBooking_CheckInDateLessThanEqualAndBooking_CheckOutDateGreaterThanEqual(
            Long roomId,
            BookingStatus status,
            LocalDate checkOut,
            LocalDate checkIn
    );

}