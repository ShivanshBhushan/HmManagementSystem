package com.example.sb.airbnbapp.clone.service;

import com.example.sb.airbnbapp.clone.dto.HotelDto;
import com.example.sb.airbnbapp.clone.entities.Hotel;
import com.example.sb.airbnbapp.clone.entities.Room;
import com.example.sb.airbnbapp.clone.exceptions.ResourceNotFoundException;
import com.example.sb.airbnbapp.clone.repositories.HotelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;

    @Override
    public HotelDto createNewHotel(HotelDto hotelDto) {
        log.info("Creating new hotel with name {}", hotelDto.getName());
        Hotel hotel = modelMapper.map(hotelDto, Hotel.class);
        hotel.setActive(false);
        hotel = hotelRepository.save(hotel);
        log.info("Created new hotel with Id {}", hotel.getId());
        return modelMapper.map(hotelDto, HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("Getting hotel with Id {}", id);
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Hotel not found with id: "+ id));
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public HotelDto updateHotelByID(Long id, HotelDto hotelDto) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));
        modelMapper.map(hotelDto, hotel);
        hotel.setId(id);
        hotel = hotelRepository.save(hotel);
        return modelMapper.map(hotel,HotelDto.class);
    }

    @Override
    public void deleteHotelByID(Long id) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Hotel not found with id: "+id)
        );
        hotelRepository.deleteById(id);
        List<Room> rooms = hotel.getRooms();
        for(Room room: rooms) {
            inventoryService.deleteFutureInventories(room);
        }
    }

    @Override
    @Transactional
    public void activateHotel(Long id) {
        Hotel hotel = hotelRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Hotel not found with id" + id));
        hotel.setActive(true);
        hotel = hotelRepository.save(hotel);
        for(Room room: hotel.getRooms()){
            inventoryService.setInventoryForAYear(room);
        }
    }
}
