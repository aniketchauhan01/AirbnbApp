package com.aniket.project.AirbnbApp.dto;

import com.aniket.project.AirbnbApp.entities.Booking;
import com.aniket.project.AirbnbApp.entities.User;
import com.aniket.project.AirbnbApp.entities.enums.Gender;
import jakarta.persistence.*;

import java.util.Set;

public class GuestDto {
    private Long id;
    private User user;
    private String name;
    private Gender gender;
    private Integer age;
    private Set<Booking> bookings;
}
