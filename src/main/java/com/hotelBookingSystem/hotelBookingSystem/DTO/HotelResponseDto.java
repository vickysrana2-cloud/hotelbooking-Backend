package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class HotelResponseDto {
    private Long id;
    private String name;
    private String city;
    private Double rating;
    private Integer starLevel;
}

