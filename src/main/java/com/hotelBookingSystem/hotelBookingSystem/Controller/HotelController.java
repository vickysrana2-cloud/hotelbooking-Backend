package com.hotelBookingSystem.hotelBookingSystem.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Hotel;
import com.hotelBookingSystem.hotelBookingSystem.Service.HotelService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    @GetMapping
    public List<Hotel> getActiveHotels() {
        return hotelService.getActiveHotels();
    }

    @GetMapping("/search")
    public List<Hotel> search(@RequestParam String name) {
        return hotelService.searchByName(name);
    }
}

