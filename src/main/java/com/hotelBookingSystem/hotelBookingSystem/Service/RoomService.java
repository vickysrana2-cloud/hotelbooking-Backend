package com.hotelBookingSystem.hotelBookingSystem.Service;

import com.hotelBookingSystem.hotelBookingSystem.Entity.Room;
import com.hotelBookingSystem.hotelBookingSystem.Repository.RoomRepository;
import com.hotelBookingSystem.hotelBookingSystem.exception.BookingException;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;



@Service
@RequiredArgsConstructor
public class RoomService {

	private final RoomRepository roomRepository;

	/**
	 * Create room under a hotel (Duplicate room names per hotel are not allowed)
	 */
	@Transactional
	public Room saveRoom(Room room) {

		Long hotelId = room.getHotel().getId();

		if (roomRepository.existsByHotelIdAndName(hotelId, room.getName())) {
			throw new BookingException("Room with name '" + room.getName() + "' already exists for this hotel");
		}

		return roomRepository.save(room);
	}

	/**
	 * Fetch active rooms for a hotel (Used in hotel details & booking flow)
	 */
	@Transactional(readOnly = true)
	public List<Room> getActiveRoomsByHotel(Long hotelId) {
		return roomRepository.findByHotelIdAndIsActiveTrue(hotelId);
	}

	/**
	 * Fetch room by id (CORE utility for BookingService)
	 */
	@Transactional(readOnly = true)
	public Room getById(Long roomId) {

		return roomRepository.findById(roomId)
				.orElseThrow(() -> new ResourceNotFoundException("Room not found with id: " + roomId));
	}
}
