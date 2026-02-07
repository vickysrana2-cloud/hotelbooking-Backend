package com.hotelBookingSystem.hotelBookingSystem.DTO;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class ReviewResponseDto {
    private Integer rating;
    private String comment;
    private String userName;
    private LocalDateTime createdAt;
}

