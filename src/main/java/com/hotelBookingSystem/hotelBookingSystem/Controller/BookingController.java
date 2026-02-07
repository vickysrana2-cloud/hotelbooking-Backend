package com.hotelBookingSystem.hotelBookingSystem.Controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.DTO.ApiResponse;
import com.hotelBookingSystem.hotelBookingSystem.DTO.BookingCreateRequestDto;
import com.hotelBookingSystem.hotelBookingSystem.DTO.BookingDetailsResponseDto;
import com.hotelBookingSystem.hotelBookingSystem.DTO.BookingResponseDto;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Booking;
import com.hotelBookingSystem.hotelBookingSystem.Entity.User;
import com.hotelBookingSystem.hotelBookingSystem.Service.BookingService;
import com.hotelBookingSystem.hotelBookingSystem.Service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;
    private final UserService userService;

    @PostMapping
    public BookingResponseDto createBooking(
            @RequestBody BookingCreateRequestDto dto,
            Authentication auth
    ) {
        User user = userService.getByEmail(auth.getName());

        Booking booking = bookingService.createBooking(
                user,
                dto.getRoomId(),
                dto.getRoomPlanId(),
                dto.getComboOfferId(),
                dto.getCheckInDate(),
                dto.getCheckOutDate(),
                dto.getQuantity()
        );

        return BookingResponseDto.builder()
                .bookingId(booking.getId())
                .hotelName(booking.getHotel().getName())
                .roomName(booking.getRoomPlan() != null
                        ? booking.getRoomPlan().getName()
                        : "Standard")
                .checkInDate(booking.getCheckInDate())
                .checkOutDate(booking.getCheckOutDate())
                .totalAmount(booking.getTotalAmount())
                .status(booking.getStatus().name())
                .build();
    }
    
    
 // 🔥 NEW 1️⃣ GET SINGLE BOOKING DETAILS
    @GetMapping("/{bookingId}")
    public BookingDetailsResponseDto getBookingDetails(
            @PathVariable Long bookingId,
            Authentication auth
    ) {
        User user = userService.getByEmail(auth.getName());
        return bookingService.getBookingDetails(bookingId, user);
    }

    // 🔥 NEW 2️⃣ GET ALL BOOKINGS OF CURRENT USER
    @GetMapping
    public List<BookingDetailsResponseDto> getMyBookings(
            Authentication auth
    ) {
        User user = userService.getByEmail(auth.getName());
        return bookingService.getMyBookings(user);
    }
    

    @DeleteMapping("/{bookingId}")
    public ApiResponse<String> cancelBooking(
            @PathVariable Long bookingId,
            Authentication auth
    ) {
        User user = userService.getByEmail(auth.getName());
        bookingService.cancelBooking(bookingId, user);
        return new ApiResponse<>("Booking cancelled", null);
    }
}

