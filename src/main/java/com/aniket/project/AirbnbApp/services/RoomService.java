package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.RoomDto;
import com.aniket.project.AirbnbApp.entities.Room;

import java.util.List;

public interface RoomService {
    RoomDto createNewRoom(RoomDto roomDto,Long hotelId);

    List<RoomDto> getAllRoomsInHotel(Long hotelId);

    RoomDto getRoomByID(Long hotelId,Long roomId);

    void deleteRoomByID(Long roomId);

}
