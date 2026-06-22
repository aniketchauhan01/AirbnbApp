package com.aniket.project.AirbnbApp.dto;

import com.aniket.project.AirbnbApp.entities.*;
import com.aniket.project.AirbnbApp.entities.enums.BookingStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;
@Data
public class BookingDto {
    private Long id;
//    private Hotel hotel;
//    private Room room;
    private Integer roomsCount;
//    private User user;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private LocalDateTime createdAt;
    private LocalDateTime updatesAt;
    private Payment payment;
    private BookingStatus bookingStatus;
    private Set<GuestDto> guests;

}
