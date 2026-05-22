package com.traveloop.controller;

import com.traveloop.dto.ActivityRequest;
import com.traveloop.entity.Activity;
import com.traveloop.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activities")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    // Add Activity
    @PostMapping
    public Activity addActivity(@RequestBody ActivityRequest request) {
        return activityService.addActivity(request);
    }

    // Get Activities by Trip
    @GetMapping("/{tripId}")
    public List<Activity> getActivities(@PathVariable Long tripId) {
        return activityService.getActivities(tripId);
    }
}