package com.hotelBookingSystem.hotelBookingSystem.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;


import com.hotelBookingSystem.hotelBookingSystem.Entity.User;
import com.hotelBookingSystem.hotelBookingSystem.Repository.UserRepository;
import com.hotelBookingSystem.hotelBookingSystem.enums.Role;
import com.hotelBookingSystem.hotelBookingSystem.exception.BookingException;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;


@Service
@Transactional
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    
    // Register new user
    
    public User register(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new BookingException("Email already exists");
        }

        return userRepository.save(user);
    }

    
    // Fetch user by email (used by Auth & services)
    
    public User getByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with email: " + email
                        )
                );
    }

    
    // Fetch all active users
    
    public List<User> getActiveUsers() {
        return userRepository.findByIsActiveTrue();
    }

    
    // Fetch users by role (ADMIN / USER)
    
    public List<User> getUsersByRole(Role role) {
        return userRepository.findByRole(role);
    }

    
    // Fetch user by id (common utility)
    
    public User getById(Long userId) {

        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "User not found with id: " + userId
                        )
                );
    }
}


