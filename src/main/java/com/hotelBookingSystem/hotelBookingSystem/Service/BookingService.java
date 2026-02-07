package com.hotelBookingSystem.hotelBookingSystem.Service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.hotelBookingSystem.hotelBookingSystem.DTO.BookingDetailsResponseDto;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Booking;
import com.hotelBookingSystem.hotelBookingSystem.Entity.BookingRoom;
import com.hotelBookingSystem.hotelBookingSystem.Entity.ComboOffer;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Payment;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Room;
import com.hotelBookingSystem.hotelBookingSystem.Entity.RoomPlan;
import com.hotelBookingSystem.hotelBookingSystem.Entity.User;
import com.hotelBookingSystem.hotelBookingSystem.Repository.BookingRepository;
import com.hotelBookingSystem.hotelBookingSystem.Repository.BookingRoomRepository;
import com.hotelBookingSystem.hotelBookingSystem.Repository.PaymentRepository;
import com.hotelBookingSystem.hotelBookingSystem.enums.BookingStatus;


import lombok.RequiredArgsConstructor;

import com.hotelBookingSystem.hotelBookingSystem.exception.BookingException;
import com.hotelBookingSystem.hotelBookingSystem.exception.ResourceNotFoundException;
import com.hotelBookingSystem.hotelBookingSystem.exception.UnauthorizedException;
import com.hotelBookingSystem.hotelBookingSystem.util.DateUtil;
import com.hotelBookingSystem.hotelBookingSystem.util.PriceCalculator;

import java.time.LocalDate;
import java.util.List;



@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final BookingRoomRepository bookingRoomRepository;
    private final PaymentRepository paymentRepository;


    private final RoomService roomService;
    private final RoomPlanService roomPlanService;
    private final ComboOfferService comboOfferService;

    /**
     * CORE booking method (FINAL)
     */
    @Transactional
    public Booking createBooking(
            User user,
            Long roomId,
            Long roomPlanId,
            Long comboOfferId,
            LocalDate checkIn,
            LocalDate checkOut,
            int quantity
    ) {

        // 1️⃣ Date validation
        if (checkIn == null || checkOut == null || !checkOut.isAfter(checkIn)) {
            throw new BookingException("Invalid check-in/check-out dates");
        }

        // 2️⃣ Fetch room
        Room room = roomService.getById(roomId);

        // 3️⃣ Optional room plan
        RoomPlan roomPlan = null;
        if (roomPlanId != null) {
            roomPlan = roomPlanService.getById(roomPlanId);
        }

        // 4️⃣ Optional combo offer
        ComboOffer combo = null;
        if (comboOfferId != null) {
            combo = comboOfferService.getById(comboOfferId);
        }

        // 5️⃣ Rooms required (combo overrides quantity)
        int roomsRequired = quantity;
        if (combo != null && combo.getRoomsIncluded() != null) {
            roomsRequired = combo.getRoomsIncluded();
        }

        // 6️⃣ INVENTORY CHECK (🔥 CORE)
        Integer alreadyBooked =
        	    bookingRoomRepository
        	        .countByRoomIdAndBooking_StatusNotAndBooking_CheckInDateLessThanEqualAndBooking_CheckOutDateGreaterThanEqual(
        	            roomId,
        	            BookingStatus.CANCELLED,
        	            checkOut.minusDays(1),
        	            checkIn.plusDays(1)
        	        );


        int booked = alreadyBooked == null ? 0 : alreadyBooked;
        int available = room.getTotalRooms() - booked;

        if (available < roomsRequired) {
            throw new BookingException("Not enough rooms available");
        }

        // 7️⃣ Price calculation
        long nights = DateUtil.calculateNights(checkIn, checkOut);

        double totalAmount = PriceCalculator.calculateTotal(
                room,
                roomPlan,
                combo,
                nights,
                roomsRequired
        );

        // 8️⃣ Create booking
        Booking booking = Booking.builder()
                .user(user)
                .hotel(room.getHotel())
                .roomPlan(roomPlan)
                .comboOffer(combo)
                .checkInDate(checkIn)
                .checkOutDate(checkOut)
                .totalAmount(totalAmount)
                .status(BookingStatus.PENDING)
                .build();

        bookingRepository.save(booking);

        // 9️⃣ Consume inventory (BookingRoom)
        BookingRoom bookingRoom = BookingRoom.builder()
                .booking(booking)
                .room(room)
                .quantity(roomsRequired)
                .pricePerNight(room.getBasePricePerNight())
                .build();

        bookingRoomRepository.save(bookingRoom);

        return booking;
    }
    
    
    @Transactional
    public void cancelBooking(Long bookingId, User currentUser) {

        // 1️⃣ Fetch booking
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Booking not found with id: " + bookingId
                        )
                );

        // 2️⃣ Ownership / authorization check
        if (!booking.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedException(
                    "You are not allowed to cancel this booking"
            );
        }

        // 3️⃣ Status validation
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingException("Booking already cancelled");
        }

        // 4️⃣ Update status
        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        // 5️⃣ Inventory is automatically freed 🎉
    }
    
    
    @Transactional(readOnly = true)
    public BookingDetailsResponseDto getBookingDetails(
            Long bookingId,
            User user
    ) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking not found")
                );

        // 🔐 Ownership check
        if (!booking.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("Not your booking");
        }

        // ✅ Fetch booking-room mapping
        BookingRoom bookingRoom = bookingRoomRepository
                .findByBookingId(bookingId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Booking room not found")
                );

        // ✅ Fetch payment (may be null)
        Payment payment = paymentRepository
                .findByBookingId(bookingId)
                .orElse(null);

        return BookingDetailsResponseDto.builder()
                // Booking info
                .bookingId(booking.getId())
                .bookingStatus(booking.getStatus())
                .checkInDate(booking.getCheckInDate())
                .checkOutDate(booking.getCheckOutDate())
                .quantity(bookingRoom.getQuantity())
                .bookedAt(booking.getCreatedAt())

                // Hotel / Room info
                .hotelName(booking.getHotel().getName())
                .roomName(bookingRoom.getRoom().getName())

                // Payment info
                .paymentStatus(payment != null ? payment.getStatus() : null)
                .paymentReferenceId(
                        payment != null ? payment.getPaymentReferenceId() : null
                )
                .amountPaid(
                        payment != null ? payment.getAmount() : null
                )
                .build();
    }
    
    
    @Transactional(readOnly = true)
    public List<BookingDetailsResponseDto> getMyBookings(User user) {

        List<Booking> bookings =
                bookingRepository.findByUserId(user.getId());

        return bookings.stream()
                .map(booking -> getBookingDetails(booking.getId(), user))
                .toList();
    }



    
}

