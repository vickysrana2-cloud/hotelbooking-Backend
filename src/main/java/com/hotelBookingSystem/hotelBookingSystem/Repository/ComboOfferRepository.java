package com.hotelBookingSystem.hotelBookingSystem.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.ComboOffer;

@Repository
public interface ComboOfferRepository extends JpaRepository<ComboOffer, Long> {

    List<ComboOffer> findByHotelIdAndIsActiveTrue(Long hotelId);

    List<ComboOffer> findByRoomIdAndIsActiveTrue(Long roomId);

    List<ComboOffer> findByValidFromBeforeAndValidToAfter(
            LocalDateTime now1, LocalDateTime now2
    );
}
