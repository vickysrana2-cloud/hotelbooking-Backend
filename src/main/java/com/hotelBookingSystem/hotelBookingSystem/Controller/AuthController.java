package com.hotelBookingSystem.hotelBookingSystem.Controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.DTO.ApiResponse;
import com.hotelBookingSystem.hotelBookingSystem.DTO.request.LoginRequest;
import com.hotelBookingSystem.hotelBookingSystem.DTO.request.SignupRequest;
import com.hotelBookingSystem.hotelBookingSystem.Entity.User;
import com.hotelBookingSystem.hotelBookingSystem.Service.UserService;
import com.hotelBookingSystem.hotelBookingSystem.enums.Role;
import com.hotelBookingSystem.hotelBookingSystem.exception.UnauthorizedException;
import com.hotelBookingSystem.hotelBookingSystem.security.JwtUtil;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public ApiResponse<String> signup(@Valid @RequestBody SignupRequest request) {

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .role(Role.USER)
                .build();

        userService.register(user);

        return new ApiResponse<>("User registered successfully", null);
    }

    @PostMapping("/login")
    public ApiResponse<String> login(@Valid @RequestBody LoginRequest request) {

        User user = userService.getByEmail(request.getEmail());

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new UnauthorizedException("Invalid credentials");
        }

        String token = jwtUtil.generateToken(user.getEmail());

        return new ApiResponse<>("Login successful", token);
    }
}

