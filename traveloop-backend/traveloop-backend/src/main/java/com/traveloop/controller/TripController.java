package com.traveloop.controller;

import com.traveloop.dto.TripRequest;
import com.traveloop.entity.Trip;
import com.traveloop.utils.JwtUtil;
import com.traveloop.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/trips")
public class TripController {

    @Autowired
    private TripService tripService;

    @Autowired
    private JwtUtil jwtUtil;

    // Create Trip
    @PostMapping
    public Trip createTrip(@RequestBody TripRequest request,
                           @RequestHeader("Authorization") String token) {

        String email = jwtUtil.extractEmail(token.substring(7));
        return tripService.createTrip(request, email);
    }

    // Get User Trips
    @GetMapping
    public List<Trip> getTrips(@RequestHeader("Authorization") String token) {

        String email = jwtUtil.extractEmail(token.substring(7));
        return tripService.getUserTrips(email);
    }
}