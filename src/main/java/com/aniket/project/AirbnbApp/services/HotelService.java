package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.HotelDto;
import com.aniket.project.AirbnbApp.dto.HotelInfoDto;
import com.aniket.project.AirbnbApp.entities.Hotel;
import org.jspecify.annotations.Nullable;

public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long hotelId);

    HotelDto updateHotelById(Long hotelId,HotelDto hotelDto);

    void deleteHotelById(Long hotelId);

     void activateHotel(Long hotelId);

    HotelInfoDto getHotelInfoById(long hotelId);

}
