package com.lcwr.rating.RatingService.controllers;

import com.lcwr.rating.RatingService.entities.Rating;
import com.lcwr.rating.RatingService.services.RatingServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ratings")
public class RatingController {

    @Autowired
    private RatingServices ratingServices;

    //create
    @PostMapping("/create")
     public ResponseEntity<?> createRating(@RequestBody Rating rating) {
         return ResponseEntity.status(HttpStatus.CREATED).body(ratingServices.createRating(rating));
     }
    //get all
    @GetMapping("/allratings")
     public ResponseEntity<?> getRatings() {
        return ResponseEntity.ok(ratingServices.getAllRatings());
     }

    //get ratings by userId
    @GetMapping("/users/{userId}")
    public ResponseEntity<?> getRatingsByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(ratingServices.getRatingByUserId(userId));
    }

    //get ratings by hotelId
    @GetMapping("/hotels/{hotelId}")
    public ResponseEntity<?> getRatingsByHotleId(@PathVariable String hotelId) {
        return ResponseEntity.ok(ratingServices.getRatingByHotelId(hotelId));
    }

}
