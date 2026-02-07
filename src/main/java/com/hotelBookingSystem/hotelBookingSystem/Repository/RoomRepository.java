package com.hotelBookingSystem.hotelBookingSystem.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Room;

import java.util.List;


@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelIdAndIsActiveTrue(Long hotelId);

    List<Room> findByHotelId(Long hotelId);

    boolean existsByHotelIdAndName(Long hotelId, String name);
}
