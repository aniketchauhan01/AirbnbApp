package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.BookingDto;
import com.aniket.project.AirbnbApp.dto.BookingRequest;
import com.aniket.project.AirbnbApp.entities.*;
import com.aniket.project.AirbnbApp.entities.enums.BookingStatus;
import com.aniket.project.AirbnbApp.exception.ResourceNotFoundException;
import com.aniket.project.AirbnbApp.repositories.BookingRepository;
import com.aniket.project.AirbnbApp.repositories.HotelRepository;
import com.aniket.project.AirbnbApp.repositories.InventoryRepository;
import com.aniket.project.AirbnbApp.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.beans.Transient;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService{

    private final BookingRepository bookingRepository;
    private final HotelRepository hotelRepository;
    private final RoomRepository roomRepository;
    private final InventoryRepository inventoryRepository;
    private final ModelMapper modelMapper;

    @Transactional
    @Override
    public BookingDto initializeBooking(BookingRequest bookingRequest) {
        Hotel hotel=hotelRepository.findById(bookingRequest.getHotelId()).orElseThrow(()->
                new ResourceNotFoundException("hotel not found with id:"+bookingRequest.getHotelId()));

        Room room=roomRepository.findById(bookingRequest.getRoomId()).orElseThrow(()->
                new ResourceNotFoundException("room not found with id:"+bookingRequest.getRoomId()));
        List<Inventory> inventories=inventoryRepository.findAndLockAvailableInventory(room.getId(),bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate(),
                bookingRequest.getRoomsCount());

        long daysCount= ChronoUnit.DAYS.between(bookingRequest.getCheckInDate(),bookingRequest.getCheckOutDate());

        if(inventories.size()<daysCount){
            throw new IllegalStateException("Room is not available anymore");

        }

        // reserve the rooms and update the booked count in inventories
        for(Inventory inventory:inventories){
            inventory.setBookedCount(inventory.getBookedCount()+bookingRequest.getRoomsCount());
        }

        inventoryRepository.saveAll(inventories);

        // dummy user
        User user=new User();
        user.setId(1L);

        // create booking
        Booking booking=Booking.builder()
                .bookingStatus(BookingStatus.RESERVED)
                .hotel(hotel)
                .room(room)
                .checkInDate(bookingRequest.getCheckInDate())
                .checkOutDate(bookingRequest.getCheckOutDate())
                .user(user)
                .roomsCount(bookingRequest.getRoomsCount())
                .amount(room.getBasePrice())
                .build();
        booking=bookingRepository.save(booking);
        return modelMapper.map(booking,BookingDto.class);
    }
}
