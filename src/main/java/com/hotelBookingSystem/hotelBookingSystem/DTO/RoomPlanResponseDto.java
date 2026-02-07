package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class RoomPlanResponseDto {
    private Long id;
    private String name;
    private Double priceModifier;
    private boolean freeCancellation;
    private boolean breakfastIncluded;
}

