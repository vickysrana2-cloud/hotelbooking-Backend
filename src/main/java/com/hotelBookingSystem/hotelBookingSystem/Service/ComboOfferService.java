package com.hotelBookingSystem.hotelBookingSystem.Service;

import com.hotelBookingSystem.hotelBookingSystem.Entity.ComboOffer;
import com.hotelBookingSystem.hotelBookingSystem.Repository.ComboOfferRepository;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ComboOfferService {

    private final ComboOfferRepository comboOfferRepository;

    /**
     * Fetch all currently valid combo offers
     * (Used in homepage & offers section)
     */
    @Transactional(readOnly = true)
    public List<ComboOffer> getValidCombos() {

        LocalDateTime now = LocalDateTime.now();

        return comboOfferRepository
                .findByValidFromBeforeAndValidToAfter(now, now);
    }

    /**
     * Fetch active combo offers for a specific room
     * (Booking-time combo selection)
     */
    @Transactional(readOnly = true)
    public List<ComboOffer> getActiveCombosByRoom(Long roomId) {
        return comboOfferRepository.findByRoomIdAndIsActiveTrue(roomId);
    }

    /**
     * Fetch combo offer by id
     * (CORE utility for BookingService)
     */
    @Transactional(readOnly = true)
    public ComboOffer getById(Long comboId) {

        return comboOfferRepository.findById(comboId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "ComboOffer not found with id: " + comboId
                        )
                );
    }
}

