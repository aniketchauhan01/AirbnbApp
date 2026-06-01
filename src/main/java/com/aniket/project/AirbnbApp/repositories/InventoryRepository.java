package com.aniket.project.AirbnbApp.repositories;

import com.aniket.project.AirbnbApp.entities.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {
}
