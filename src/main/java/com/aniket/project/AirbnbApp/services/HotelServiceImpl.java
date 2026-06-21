package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.HotelDto;
import com.aniket.project.AirbnbApp.dto.HotelInfoDto;
import com.aniket.project.AirbnbApp.dto.RoomDto;
import com.aniket.project.AirbnbApp.entities.Hotel;
import com.aniket.project.AirbnbApp.entities.Room;
import com.aniket.project.AirbnbApp.exception.ResourceNotFoundException;
import com.aniket.project.AirbnbApp.repositories.HotelRepository;
import com.aniket.project.AirbnbApp.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;
    private final RoomRepository roomRepository;
    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("creating a new hotel with name:{}",hotelDto.getName());
        Hotel hotel=modelMapper.map(hotelDto,Hotel.class);
        hotel.setActive(false);
        Hotel savedHotel=hotelRepository.save(hotel);
        log.info("create a new hotel with Id:{}",savedHotel.getId());

        return modelMapper.map(savedHotel,HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long hotelId) {
        log.info("getting hotel by ID:{}",hotelId);
        Hotel hotel=hotelRepository.findById(hotelId).orElseThrow(()->new ResourceNotFoundException("hotel not found with id"+hotelId));

        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long hotelId, HotelDto hotelDto) {
        log.info("updating the hotel with Id:{}",hotelId);
        Hotel hotel=hotelRepository.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("hotel not found with id:"+hotelId));

        modelMapper.map(hotelDto,hotel);
        hotel.setId(hotelId);
        hotelRepository.save(hotel);
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    @Transactional
    public void deleteHotelById(Long hotelId) {
        Hotel hotel=hotelRepository.findById(hotelId).orElseThrow(()->new ResourceNotFoundException("hotel with id not found:"+hotelId));

     for(Room room: hotel.getRooms()){
         inventoryService.deleteAllInventory(room);
         roomRepository.deleteById(room.getId());
     }
    hotelRepository.deleteById(hotelId);

    }

    @Override
    @Transactional
    public void activateHotel(Long hotelId) {
        Hotel hotel=hotelRepository.findById(hotelId).orElseThrow(()->new ResourceNotFoundException("hotel with id not found:"+hotelId));
        hotel.setActive(true);

        for(Room room: hotel.getRooms()){
            inventoryService.initializeRoomForAYear(room);
        }
    }

    @Override
    public HotelInfoDto getHotelInfoById(long hotelId) {
        Hotel hotel=hotelRepository
                .findById(hotelId)
                .orElseThrow(()->new ResourceNotFoundException("hotel with id not found:"+hotelId));

        List<RoomDto> rooms= hotel.getRooms()
                .stream()
                .map((element)->modelMapper.map(element,RoomDto.class))
                .toList();

        return new HotelInfoDto(modelMapper.map(hotel,HotelDto.class),rooms);
    }
}
