package com.hotelBookingSystem.hotelBookingSystem.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Hotel;

import java.util.List;


@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByIsActiveTrue();
    List<Hotel> findByNameContainingIgnoreCase(String name);

    List<Hotel> findByRatingGreaterThanEqual(Double rating);

    List<Hotel> findByStarLevel(Integer starLevel);
}
