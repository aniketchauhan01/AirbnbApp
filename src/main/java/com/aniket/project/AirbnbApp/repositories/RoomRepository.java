package com.aniket.project.AirbnbApp.repositories;

import com.aniket.project.AirbnbApp.entities.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoomRepository extends JpaRepository<Room,Long> {
    Optional<Room> findByIdAndHotelId(Long id,Long hotelId);
}
