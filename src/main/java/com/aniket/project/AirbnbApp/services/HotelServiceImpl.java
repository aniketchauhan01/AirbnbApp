package com.aniket.project.AirbnbApp.services;

import com.aniket.project.AirbnbApp.dto.HotelDto;
import com.aniket.project.AirbnbApp.entities.Hotel;
import com.aniket.project.AirbnbApp.exception.ResourceNotFoundException;
import com.aniket.project.AirbnbApp.repositories.HotelRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService{
    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("creating a new hotel with name:{}",hotelDto.getName());
        Hotel hotel=modelMapper.map(hotelDto,Hotel.class);
        hotel.setActive(false);
        Hotel savedHotel=hotelRepository.save(hotel);
        log.info("create a new hotel with Id:{}",savedHotel.getId());

        return modelMapper.map(savedHotel,HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("getting hotel by ID:{}",id);
        Hotel hotel=hotelRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("hotel not found with id"+id));

        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
        log.info("updating the hotel with Id:{}",id);
        Hotel hotel=hotelRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("hotel not found with id:"+id));

        modelMapper.map(hotelDto,hotel);
        hotel.setId(id);
        hotelRepository.save(hotel);
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public void deleteHotelById(Long id) {
     boolean exist=hotelRepository.existsById(id);
     if(!exist) throw  new ResourceNotFoundException("hotel not found with Id"+id);

     hotelRepository.deleteById(id);
         //  //
    }


}
