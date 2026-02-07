package com.hotelBookingSystem.hotelBookingSystem.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Hotel;
import com.hotelBookingSystem.hotelBookingSystem.Repository.HotelRepository;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;


import lombok.RequiredArgsConstructor;




@Service
@Transactional
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;

    /**
     * Create or update hotel
     * (ADMIN only – enforced at controller/security level)
     */
    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    /**
     * Fetch hotel by id (core utility)
     */
    public Hotel getById(Long hotelId) {

        return hotelRepository.findById(hotelId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Hotel not found with id: " + hotelId
                        )
                );
    }

    /**
     * Fetch all active hotels (public listing)
     */
    @Transactional(readOnly = true)
    public List<Hotel> getActiveHotels() {
        return hotelRepository.findByIsActiveTrue();
    }

    /**
     * Search hotels by name (case-insensitive)
     */
    @Transactional(readOnly = true)
    public List<Hotel> searchByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Hotel name must not be empty");
        }

        return hotelRepository.findByNameContainingIgnoreCase(name.trim());
    }
}


