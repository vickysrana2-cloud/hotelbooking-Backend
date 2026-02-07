package com.hotelBookingSystem.hotelBookingSystem.Controller;

import org.springframework.security.core.Authentication;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.DTO.ApiResponse;
import com.hotelBookingSystem.hotelBookingSystem.Service.UserService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ApiResponse<String> getProfile(Authentication auth) {
        return new ApiResponse<>("Logged in user", auth.getName());
    }
}

