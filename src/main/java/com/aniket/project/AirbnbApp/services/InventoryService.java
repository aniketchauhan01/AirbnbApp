package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.entities.Inventory;
import com.aniket.project.AirbnbApp.entities.Room;

public interface InventoryService {
    void initializeRoomForAYear(Room room);

    void deleteFutureInventory(Room room);
}
