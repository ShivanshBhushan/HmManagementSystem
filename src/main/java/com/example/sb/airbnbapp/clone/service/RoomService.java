package com.example.sb.airbnbapp.clone.service;

import com.example.sb.airbnbapp.clone.dto.RoomDto;
import com.example.sb.airbnbapp.clone.entities.Room;

import java.util.List;

public interface RoomService {

    RoomDto createNewRoom(Long HotelId,RoomDto roomDto);

    List<RoomDto> getAllRoomsInHotel(Long HotelId);

    RoomDto getRoomById(Long RoomId);

    void deleteRoomById(Long RoomId);
}
