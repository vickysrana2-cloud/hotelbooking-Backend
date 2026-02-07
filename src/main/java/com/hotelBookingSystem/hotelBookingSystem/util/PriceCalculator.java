package com.hotelBookingSystem.hotelBookingSystem.util;

import com.hotelBookingSystem.hotelBookingSystem.Entity.ComboOffer;
import com.hotelBookingSystem.hotelBookingSystem.Entity.Room;
import com.hotelBookingSystem.hotelBookingSystem.Entity.RoomPlan;

public class PriceCalculator {

    private PriceCalculator() {}

    public static double calculateTotal(
            Room room,
            RoomPlan plan,
            ComboOffer combo,
            long nights,
            int quantity
    ) {

        double basePrice = room.getBasePricePerNight();

        if (plan != null) {
            basePrice += plan.getPriceModifier();
        }

        double total = basePrice * nights * quantity;

        if (combo != null && combo.getDiscountAmount() != null) {
            total -= combo.getDiscountAmount();
        }

        return Math.max(total, 0);
    }
}
