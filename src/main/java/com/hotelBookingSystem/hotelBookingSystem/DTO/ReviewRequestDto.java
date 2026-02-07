package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ReviewRequestDto {
    private Long hotelId;
    private Integer rating;
    private String comment;
}

