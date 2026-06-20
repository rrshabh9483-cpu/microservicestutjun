package com.lcwr.rating.RatingService.services;

import com.lcwr.rating.RatingService.entities.Rating;

import java.util.List;

public interface RatingServices {

    //create
    Rating createRating(Rating rating);

    //get all
    List<Rating> getAllRatings();

    //get  all by userId
    List<Rating>  getRatingByUserId(String userId);

    //get  all by hotelId
    List<Rating>  getRatingByHotelId(String hotelId);
}
