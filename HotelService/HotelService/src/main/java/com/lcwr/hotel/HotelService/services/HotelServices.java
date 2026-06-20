package com.lcwr.hotel.HotelService.services;

import com.lcwr.hotel.HotelService.entities.Hotel;

import java.util.List;

public interface HotelServices {

    //create
    Hotel createHotel(Hotel hotel);

    //getAll
    List<Hotel> getAllHotels();

    //get single
    Hotel getHotel(String id);
}
