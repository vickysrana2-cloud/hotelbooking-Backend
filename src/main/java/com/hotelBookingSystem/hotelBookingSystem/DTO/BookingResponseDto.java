package com.hotelBookingSystem.hotelBookingSystem.DTO;

import java.time.LocalDate;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class BookingResponseDto {

    private Long bookingId;
    private String hotelName;
    private String roomName;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private Integer quantity;
    private Double totalAmount;
    private String status;

}

