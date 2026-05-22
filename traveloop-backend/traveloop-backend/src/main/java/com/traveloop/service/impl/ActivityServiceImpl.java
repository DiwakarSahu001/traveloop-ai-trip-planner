package com.traveloop.service.impl;

import com.traveloop.dto.ActivityRequest;
import com.traveloop.entity.Activity;
import com.traveloop.entity.Trip;
import com.traveloop.repository.ActivityRepository;
import com.traveloop.repository.TripRepository;
import com.traveloop.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityServiceImpl implements ActivityService {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private TripRepository tripRepository;

    @Override
    public Activity addActivity(ActivityRequest request) {

        Trip trip = tripRepository.findById(request.getTripId())
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        Activity activity = new Activity();
        activity.setTrip(trip);
        activity.setTitle(request.getTitle());
        activity.setLocation(request.getLocation());
        activity.setTime(request.getTime());
        activity.setDescription(request.getDescription());

        return activityRepository.save(activity);
    }

    @Override
    public List<Activity> getActivities(Long tripId) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        return activityRepository.findByTrip(trip);
    }
}