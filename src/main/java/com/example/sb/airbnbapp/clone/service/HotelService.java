package com.example.sb.airbnbapp.clone.service;


import com.example.sb.airbnbapp.clone.dto.HotelDto;
import com.example.sb.airbnbapp.clone.entities.Hotel;

public interface HotelService {
    HotelDto createNewHotel(HotelDto hotelDto);

    HotelDto getHotelById(Long id);

    HotelDto updateHotelByID(Long id, HotelDto hotelDto);

    void deleteHotelByID(Long id);

    void activateHotel(Long id);
}
