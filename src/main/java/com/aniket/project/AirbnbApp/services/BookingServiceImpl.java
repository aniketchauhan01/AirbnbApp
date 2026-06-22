package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.BookingDto;
import com.aniket.project.AirbnbApp.dto.BookingRequest;
import com.aniket.project.AirbnbApp.dto.GuestDto;
import com.aniket.project.AirbnbApp.entities.*;
import com.aniket.project.AirbnbApp.entities.enums.BookingStatus;
import com.aniket.project.AirbnbApp.exception.ResourceNotFoundException;
import com.aniket.project.AirbnbApp.repositories.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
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
    private final GuestRepository guestRepository;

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
//            int currentCount=(inventory.getBookedCount()==null?0:inventory.getBookedCount());
            inventory.setReservedCount(inventory.getReservedCount()+bookingRequest.getRoomsCount());
        }

//        inventoryRepository.saveAll(inventories);

        // create booking
        Booking booking=Booking.builder()
                .bookingStatus(BookingStatus.RESERVED)
                .hotel(hotel)
                .room(room)
                .checkInDate(bookingRequest.getCheckInDate())
                .checkOutDate(bookingRequest.getCheckOutDate())
                .user(getCurrentUser())
                .roomsCount(bookingRequest.getRoomsCount())
                .amount(room.getBasePrice())
                .build();
        return modelMapper.map(bookingRepository.save(booking),BookingDto.class);
    }

    @Override
    public BookingDto addGuests(Long bookingId, List<GuestDto> guestDtoList) {
        Booking booking=bookingRepository.findById(bookingId).orElseThrow(()->
                new ResourceNotFoundException("Booking with the id not found"));
        if(hasBookingExpired(booking)){
            throw new IllegalStateException("Booking is already expired");
        }
        if(booking.getBookingStatus()!=BookingStatus.RESERVED){
            throw new IllegalStateException("Booking is not under reserved state, cannot add guests");
        }
        for(GuestDto guestDto:guestDtoList){
            Guest guest=modelMapper.map(guestDto,Guest.class);
            guest.setUser(getCurrentUser());
            guest= guestRepository.save(guest);
            booking.getGuests().add(guest);
        }
        booking.setBookingStatus(BookingStatus.GUESTS_ADDED);
        bookingRepository.save(booking);
        return modelMapper.map(booking, BookingDto.class);
    }

    public boolean hasBookingExpired(Booking booking){
        return booking.getCreatedAt().plusMinutes(10).isBefore(LocalDateTime.now());
    }

    public User getCurrentUser(){
        User user=new User();
        user.setId(1L);
        return user;

    }
}
