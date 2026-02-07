package com.hotelBookingSystem.hotelBookingSystem.Controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hotelBookingSystem.hotelBookingSystem.DTO.RoomCreateRequestDto;
import com.hotelBookingSystem.hotelBookingSystem.DTO.RoomResponseDto;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Room;
import com.hotelBookingSystem.hotelBookingSystem.Service.RoomService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public RoomResponseDto createRoom(@RequestBody RoomCreateRequestDto dto) {

        Room room = Room.builder()
                .name(dto.getName())
                .maxAdults(dto.getMaxAdults())
                .maxChildren(dto.getMaxChildren())
                .bedType(dto.getBedType())
                .basePricePerNight(dto.getBasePricePerNight())
                .totalRooms(dto.getTotalRooms())
                .build();

        Room saved = roomService.saveRoom(room);

        return RoomResponseDto.builder()
                .id(saved.getId())
                .name(saved.getName())
                .pricePerNight(saved.getBasePricePerNight())
                .build();
    }

    @GetMapping("/hotel/{hotelId}")
    public List<Room> getRooms(@PathVariable Long hotelId) {
        return roomService.getActiveRoomsByHotel(hotelId);
    }
}

