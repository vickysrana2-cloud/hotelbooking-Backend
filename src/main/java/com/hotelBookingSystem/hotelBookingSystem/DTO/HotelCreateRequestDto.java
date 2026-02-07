package com.hotelBookingSystem.hotelBookingSystem.DTO;

import java.time.LocalTime;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class HotelCreateRequestDto {
    private String name;
    private String description;
    private Integer starLevel;
    private LocalTime checkInTime;
    private LocalTime checkOutTime;

    // Address
    private String street;
    private String city;
    private String state;
    private String country;
    private String zipCode;
}

