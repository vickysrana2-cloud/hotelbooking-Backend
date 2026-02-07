package com.hotelBookingSystem.hotelBookingSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Guest;

@Repository
public interface GuestRepository extends JpaRepository<Guest, Long> {

    List<Guest> findByBookingId(Long bookingId);
}
