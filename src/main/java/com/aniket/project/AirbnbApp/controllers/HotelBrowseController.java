package com.aniket.project.AirbnbApp.controllers;

import com.aniket.project.AirbnbApp.dto.HotelDto;
import com.aniket.project.AirbnbApp.dto.HotelInfoDto;
import com.aniket.project.AirbnbApp.dto.HotelSearchRequest;
import com.aniket.project.AirbnbApp.repositories.InventoryRepository;
import com.aniket.project.AirbnbApp.services.HotelService;
import com.aniket.project.AirbnbApp.services.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelBrowseController {

    private final InventoryService inventoryService;
    private final HotelService hotelService;
    @GetMapping("/search")
    public ResponseEntity<Page<HotelDto>> searchHotels(@RequestBody HotelSearchRequest hotelSearchRequest){
        Page<HotelDto> page=inventoryService.searchHotels(hotelSearchRequest);
        return ResponseEntity.ok(page);
    }

    @GetMapping("{hotelId}/info")
    public ResponseEntity<HotelInfoDto> getHotelInfo(@PathVariable long hotelId){
        return ResponseEntity.ok(hotelService.getHotelInfoById(hotelId));
    }
}
