package com.aniket.project.AirbnbApp.repositories;

import com.aniket.project.AirbnbApp.entities.Guest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}