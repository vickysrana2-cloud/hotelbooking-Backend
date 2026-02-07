package com.hotelBookingSystem.hotelBookingSystem.Service;


import com.hotelBookingSystem.hotelBookingSystem.Entity.RoomPlan;
import com.hotelBookingSystem.hotelBookingSystem.Repository.RoomPlanRepository;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomPlanService {

    private final RoomPlanRepository roomPlanRepository;

    /**
     * Fetch active plans for a room
     * (Used in room details & booking flow)
     */
    @Transactional(readOnly = true)
    public List<RoomPlan> getActivePlans(Long roomId) {
        return roomPlanRepository.findByRoomIdAndIsActiveTrue(roomId);
    }

    /**
     * Fetch all plans with free cancellation
     * (UX-level filtering)
     */
    @Transactional(readOnly = true)
    public List<RoomPlan> getFreeCancellationPlans() {
        return roomPlanRepository.findByFreeCancellationTrue();
    }

    /**
     * Fetch room plan by id
     * (CORE utility for BookingService)
     */
    @Transactional(readOnly = true)
    public RoomPlan getById(Long planId) {

        return roomPlanRepository.findById(planId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "RoomPlan not found with id: " + planId
                        )
                );
    }
}


