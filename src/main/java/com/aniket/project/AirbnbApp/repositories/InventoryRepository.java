package com.aniket.project.AirbnbApp.repositories;

import com.aniket.project.AirbnbApp.entities.Inventory;
import com.aniket.project.AirbnbApp.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
    void deleteByDateAfterAndRoom(LocalDate date, Room room);
}
