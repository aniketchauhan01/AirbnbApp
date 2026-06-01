package com.aniket.project.AirbnbApp.dto;

import com.aniket.project.AirbnbApp.entities.Hotel;
import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@Data
public class RoomDto {
    private Long id;
    private String type;
    private BigDecimal basePrice;
    private String []photos;
    private String[] amenities;
    private Integer totalCount;
    private Integer capacity;
}
