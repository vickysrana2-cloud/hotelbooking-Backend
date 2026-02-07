package com.hotelBookingSystem.hotelBookingSystem.util;


import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateUtil {

    private DateUtil() {}

    public static long calculateNights(LocalDate checkIn, LocalDate checkOut) {
        return ChronoUnit.DAYS.between(checkIn, checkOut);
    }
}

