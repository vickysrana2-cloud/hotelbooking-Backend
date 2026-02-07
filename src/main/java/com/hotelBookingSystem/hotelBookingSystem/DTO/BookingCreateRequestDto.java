package com.hotelBookingSystem.hotelBookingSystem.DTO;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingCreateRequestDto {

    private Long hotelId;
    private Long roomId;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private Integer quantity;

    // Optional (mutually exclusive)
    private Long roomPlanId;
    private Long comboOfferId;
}


