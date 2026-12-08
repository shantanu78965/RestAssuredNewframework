
package com.api.automation.utils;

import com.api.automation.models.request.BookingDates;
import com.api.automation.models.request.BookingRequest;

public class TestDataFactory {

    public static BookingRequest createBookingData() {

        BookingDates dates = new BookingDates(
                "2026-12-10",
                "2026-12-15"
        );

        BookingRequest booking = new BookingRequest(
                "Shantanu",
                "Mhala",
                1500,
                true,
                dates,
                "Breakfast"
        );

        return booking;
    }

    public static BookingRequest createUpdatedBookingData() {

        BookingDates dates = new BookingDates(
                "2026-12-20",
                "2026-12-25"
        );

        return new BookingRequest(
                "Shantanu",
                "Mhala",
                2000,
                true,
                dates,
                "Dinner"
        );
    }
}
