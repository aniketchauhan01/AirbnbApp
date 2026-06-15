package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.RoomDto;
import com.aniket.project.AirbnbApp.entities.Hotel;
import com.aniket.project.AirbnbApp.entities.Room;
import com.aniket.project.AirbnbApp.exception.ResourceNotFoundException;
import com.aniket.project.AirbnbApp.repositories.HotelRepository;
import com.aniket.project.AirbnbApp.repositories.RoomRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService{
    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;
    @Override
    public RoomDto createNewRoom(RoomDto roomDto,Long hotelId) {
        log.info("creating a new room in hotel");
        Hotel hotel=hotelRepository.findById(hotelId).orElseThrow(()->new ResourceNotFoundException("hotel not exist with id:"+hotelId));

        Room room= modelMapper.map(roomDto,Room.class);
        room.setHotel(hotel);
        room= roomRepository.save(room);

        if(hotel.getActive()){
        inventoryService.initializeRoomForAYear(room);
        }

        return modelMapper.map(room,RoomDto.class);



    }

    @Override
    public List<RoomDto> getAllRoomsInHotel(Long hotelId) {
        log.info("getting All rooms in hotel with id:{}",hotelId);
        Hotel hotel=hotelRepository.findById(hotelId).orElseThrow(()->new ResourceNotFoundException("hotel not exist with id:"+hotelId));

        return hotel.getRooms()
                .stream()
                .map((element)->modelMapper.map(element,RoomDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoomDto getRoomByID(Long hotelId,Long roomId) {
        log.info("getting rooms in hotel with id {} for hotel id:{}",roomId,hotelId);
        if(!hotelRepository.existsById(hotelId)){
            throw new ResourceNotFoundException("Hotel does not exist with id:"+hotelId);
        }

        Room room=roomRepository.findByIdAndHotelId(roomId,hotelId).orElseThrow(()->new ResourceNotFoundException(
                        "Room with id " + roomId + " not found in hotel with id " + hotelId));

//        Room room=roomRepository.findById(roomId).
//                filter(room1 -> room1.getHotel().getId().equals(hotelId)).orElseThrow(()->new ResourceNotFoundException(
//                        "Room with id " + roomId + " not found in hotel with id " + hotelId));
        return modelMapper.map(room,RoomDto.class);
    }

    @Override
    @Transactional
    public void deleteRoomByID(Long roomId) {
        Room room=roomRepository.findById(roomId).orElseThrow(()-> new ResourceNotFoundException("room not found with id:"+roomId));
        inventoryService.deleteFutureInventory(room);

        roomRepository.deleteById(roomId);

    }
}
