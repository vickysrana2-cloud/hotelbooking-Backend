package com.hotelBookingSystem.hotelBookingSystem.DTO;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class RoomResponseDto {
    private Long id;
    private String name;
    private Double pricePerNight;
    private Integer availableRooms;
}

