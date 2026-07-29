package com.example.sb.airbnbapp.clone.service;

import com.example.sb.airbnbapp.clone.dto.HotelDto;
import com.example.sb.airbnbapp.clone.dto.RoomDto;
import com.example.sb.airbnbapp.clone.entities.Hotel;
import com.example.sb.airbnbapp.clone.entities.Room;
import com.example.sb.airbnbapp.clone.exceptions.ResourceNotFoundException;
import com.example.sb.airbnbapp.clone.repositories.HotelRepository;
import com.example.sb.airbnbapp.clone.repositories.InventoryRepository;
import com.example.sb.airbnbapp.clone.repositories.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final InventoryService inventoryService;
    private final ModelMapper modelMapper;

    @Override
    public RoomDto createNewRoom(Long HotelId,RoomDto roomDto) {
        log.info("Creating a new Room");
        Hotel hotel = hotelRepository.findById(HotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));
        Room room = modelMapper.map(roomDto, Room.class);
        room.setHotel(hotel);
        room = roomRepository.save(room);
        if(hotel.getActive()){
            inventoryService.setInventoryForAYear(room); 
        }
        return modelMapper.map(room, RoomDto.class);
    }

    @Override
    public List<RoomDto> getAllRoomsInHotel(Long HotelId) {
        Hotel hotel = hotelRepository.findById(HotelId).orElseThrow(() -> new ResourceNotFoundException("Hotel not found"));
        return hotel.getRooms().stream().map((element) ->
                modelMapper.map(element, RoomDto.class)).collect(Collectors.toList());
    }

    @Override
    public RoomDto getRoomById(Long RoomId) {
        Room room = roomRepository.findById(RoomId).orElseThrow(
                () -> new ResourceNotFoundException("Room not found with id: "+RoomId)
        );
        return modelMapper.map(room,RoomDto.class);
    }

    @Override
    public void deleteRoomById(Long RoomId) {
        Room room = roomRepository.findById(RoomId).orElseThrow(
                ()-> new ResourceNotFoundException("Room not found with id: "+ RoomId)
        );
        roomRepository.deleteById(RoomId);
        inventoryService.deleteFutureInventories(room) ;
    }
}
