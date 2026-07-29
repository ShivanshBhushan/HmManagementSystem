package com.example.sb.airbnbapp.clone.controller;


import com.example.sb.airbnbapp.clone.dto.HotelDto;
import com.example.sb.airbnbapp.clone.service.HotelService;
import com.example.sb.airbnbapp.clone.service.HotelServiceImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin/hotels")
@RequiredArgsConstructor
@Slf4j
public class HotelController {

    private final HotelService hotelService;

    @PostMapping("/")
    public ResponseEntity<HotelDto> createNewHotel(@RequestBody HotelDto hotelDto){
        log.info("Attempting to create a new hotel with name {}", hotelDto.getName());
        HotelDto hotel = hotelService.createNewHotel(hotelDto);
        return new ResponseEntity<>(hotel, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HotelDto> getHotelById(@PathVariable Long id){
        log.info("Attempting to find hotel by id: {}", id);
        HotelDto hotel = hotelService.getHotelById(id);
        return new ResponseEntity<>(hotel,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<HotelDto> updateHotelById(@PathVariable Long id, @RequestBody HotelDto hotelDto){
        HotelDto hotelDto1 = hotelService.updateHotelByID(id,hotelDto);
        return new ResponseEntity<>(hotelDto1,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<HotelDto> deleteHotelById(@PathVariable Long id){
        hotelService.deleteHotelByID(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<HotelDto> activateHotelById(@PathVariable Long id){
        hotelService.activateHotel(id);
        return ResponseEntity.noContent().build();
    }

}
