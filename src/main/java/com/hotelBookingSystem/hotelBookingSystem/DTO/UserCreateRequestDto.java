package com.hotelBookingSystem.hotelBookingSystem.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class UserCreateRequestDto {
    private String name;
    private String email;
    private String password;
    private String phone;
}
