package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.HotelDto;
import com.aniket.project.AirbnbApp.dto.HotelSearchRequest;
import com.aniket.project.AirbnbApp.entities.Inventory;
import com.aniket.project.AirbnbApp.entities.Room;
import org.springframework.data.domain.Page;

public interface InventoryService {
    void initializeRoomForAYear(Room room);

    void deleteAllInventory(Room room);

    Page<HotelDto> searchHotels(HotelSearchRequest hotelSearchRequest);
}
