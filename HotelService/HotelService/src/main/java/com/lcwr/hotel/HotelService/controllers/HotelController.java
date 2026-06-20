package com.lcwr.hotel.HotelService.controllers;

import com.lcwr.hotel.HotelService.entities.Hotel;
import com.lcwr.hotel.HotelService.services.HotelServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotel")
public class HotelController {

    @Autowired
    private HotelServices hotelServices;

    //create
    @PostMapping("/saveHotel")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel) {
        return ResponseEntity.ok(hotelServices.createHotel(hotel));
    }
    //get single
    @GetMapping("/hotels/{id}")
    public ResponseEntity<?> getHotel(@PathVariable String id) {
        return ResponseEntity.ok(hotelServices.getHotel(id));
    }

    //get all
    @GetMapping("/hotels")
    public ResponseEntity<List<Hotel>> fetchAllHotels() {
        return ResponseEntity.ok(hotelServices.getAllHotels());
    }
}
