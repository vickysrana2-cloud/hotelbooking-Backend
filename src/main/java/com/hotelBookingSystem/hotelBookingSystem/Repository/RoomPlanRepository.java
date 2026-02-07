package com.hotelBookingSystem.hotelBookingSystem.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotelBookingSystem.hotelBookingSystem.Entity.RoomPlan;


@Repository
public interface RoomPlanRepository extends JpaRepository<RoomPlan, Long> {

    List<RoomPlan> findByRoomIdAndIsActiveTrue(Long roomId);

    List<RoomPlan> findByFreeCancellationTrue();

    List<RoomPlan> findByBreakfastIncludedTrue();
}
