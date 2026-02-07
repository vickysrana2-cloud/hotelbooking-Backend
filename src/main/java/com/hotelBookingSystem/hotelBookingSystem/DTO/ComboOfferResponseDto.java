package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class ComboOfferResponseDto {
    private Long id;
    private String title;
    private Integer roomsIncluded;
    private Double discountAmount;
    private Integer minNights;
}

