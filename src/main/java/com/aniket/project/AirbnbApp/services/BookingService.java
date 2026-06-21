package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.BookingDto;
import com.aniket.project.AirbnbApp.dto.BookingRequest;
import org.jspecify.annotations.Nullable;

public interface BookingService {
    BookingDto initializeBooking(BookingRequest bookingRequest);

}
