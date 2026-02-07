package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class RoomCreateRequestDto {
    private Long hotelId;
    private String name;
    private Integer maxAdults;
    private Integer maxChildren;
    private String bedType;
    private Double basePricePerNight;
    private Integer totalRooms;
}

