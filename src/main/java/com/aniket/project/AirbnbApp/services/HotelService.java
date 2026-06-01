package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.HotelDto;
import com.aniket.project.AirbnbApp.entities.Hotel;

public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelById(Long id,HotelDto hotelDto);

    void deleteHotelById(Long id);
}
