package com.traveloop.service;

import com.traveloop.dto.TripRequest;
import com.traveloop.entity.Trip;

import java.util.List;

public interface TripService {

    Trip createTrip(TripRequest request, String email);

    List<Trip> getUserTrips(String email);
}