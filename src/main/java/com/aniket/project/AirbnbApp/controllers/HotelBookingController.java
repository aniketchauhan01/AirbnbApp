package com.aniket.project.AirbnbApp.controllers;

import com.aniket.project.AirbnbApp.dto.BookingDto;
import com.aniket.project.AirbnbApp.dto.BookingRequest;
import com.aniket.project.AirbnbApp.dto.GuestDto;
import com.aniket.project.AirbnbApp.services.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
public class HotelBookingController {
    private final BookingService bookingService;

    @PostMapping("/init")
    public ResponseEntity<BookingDto> initializeBooking(@RequestBody BookingRequest bookingRequest){
        return ResponseEntity.ok(bookingService.initializeBooking(bookingRequest));
    }

    @PostMapping("/{bookingId}/addGuest")
    public ResponseEntity<BookingDto>  addGuests(@PathVariable Long bookingId, @RequestBody List<GuestDto> guestDtoList){
    return ResponseEntity.ok(bookingService.addGuests(bookingId,guestDtoList));
    }

}
