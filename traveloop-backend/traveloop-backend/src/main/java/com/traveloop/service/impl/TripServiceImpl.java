package com.traveloop.service.impl;

import com.traveloop.dto.TripRequest;
import com.traveloop.entity.Trip;
import com.traveloop.entity.User;
import com.traveloop.repository.TripRepository;
import com.traveloop.repository.UserRepository;
import com.traveloop.service.TripService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TripServiceImpl implements TripService {

    @Autowired
    private TripRepository tripRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Trip createTrip(TripRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Trip trip = new Trip();
        trip.setTitle(request.getTitle());
        trip.setDestination(request.getDestination());
        trip.setStartDate(request.getStartDate());
        trip.setEndDate(request.getEndDate());
        trip.setBudget(request.getBudget());
        trip.setUser(user);

        return tripRepository.save(trip);
    }

    @Override
    public List<Trip> getUserTrips(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return tripRepository.findByUser(user);
    }
}