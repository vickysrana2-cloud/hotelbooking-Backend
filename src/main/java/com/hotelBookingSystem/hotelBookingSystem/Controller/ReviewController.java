package com.hotelBookingSystem.hotelBookingSystem.Controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.DTO.ReviewRequestDto;
import com.hotelBookingSystem.hotelBookingSystem.DTO.ReviewResponseDto;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Hotel;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Review;
import com.hotelBookingSystem.hotelBookingSystem.Entity.User;
import com.hotelBookingSystem.hotelBookingSystem.Service.ReviewService;
import com.hotelBookingSystem.hotelBookingSystem.Service.UserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final UserService userService;

    @PostMapping
    public ReviewResponseDto addReview(
            @RequestBody ReviewRequestDto dto,
            Authentication auth
    ) {
        User user = userService.getByEmail(auth.getName());

        Review review = Review.builder()
                .rating(dto.getRating())
                .comment(dto.getComment())
                .user(user)
                .hotel(Hotel.builder().id(dto.getHotelId()).build())
                .build();

        Review saved = reviewService.addReview(review);

        return ReviewResponseDto.builder()
                .rating(saved.getRating())
                .comment(saved.getComment())
                .userName(user.getName())
                .createdAt(saved.getCreatedAt())
                .build();
    }
}

