package com.hotelBookingSystem.hotelBookingSystem.Service;


import com.hotelBookingSystem.hotelBookingSystem.Entity.Review;
import com.hotelBookingSystem.hotelBookingSystem.Repository.ReviewRepository;
import com.hotelBookingSystem.hotelBookingSystem.exception.BookingException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;



@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;

    /**
     * Add review for a hotel
     * Rule: One review per user per hotel
     */
    @Transactional
    public Review addReview(Review review) {

        Long userId = review.getUser().getId();
        Long hotelId = review.getHotel().getId();

        if (reviewRepository.existsByUserIdAndHotelId(userId, hotelId)) {
            throw new BookingException(
                    "Review already submitted for this hotel"
            );
        }

        return reviewRepository.save(review);
    }

    /**
     * Fetch all reviews for a hotel
     * (Used for hotel details & rating calculation)
     */
    @Transactional(readOnly = true)
    public List<Review> getHotelReviews(Long hotelId) {
        return reviewRepository.findByHotelId(hotelId);
    }
}

