package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.BookingDto;
import com.aniket.project.AirbnbApp.dto.BookingRequest;
import com.aniket.project.AirbnbApp.dto.GuestDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface BookingService {
    BookingDto initializeBooking(BookingRequest bookingRequest);

    BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList);

}
