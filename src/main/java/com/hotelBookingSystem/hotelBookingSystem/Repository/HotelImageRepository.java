package com.hotelBookingSystem.hotelBookingSystem.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.HotelImage;

import java.util.List;
import java.util.Optional;

@Repository
public interface HotelImageRepository extends JpaRepository<HotelImage, Long> {

    List<HotelImage> findByHotelId(Long hotelId);

    Optional<HotelImage> findByHotelIdAndIsPrimaryTrue(Long hotelId);
}
