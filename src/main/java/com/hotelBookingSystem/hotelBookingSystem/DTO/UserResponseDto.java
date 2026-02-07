package com.hotelBookingSystem.hotelBookingSystem.DTO;

import com.hotelBookingSystem.hotelBookingSystem.enums.Role;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Builder
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private Role role;
}
