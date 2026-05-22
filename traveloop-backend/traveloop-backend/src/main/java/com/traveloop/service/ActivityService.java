package com.traveloop.service;

import com.traveloop.dto.ActivityRequest;
import com.traveloop.entity.Activity;

import java.util.List;

public interface ActivityService {

    Activity addActivity(ActivityRequest request);

    List<Activity> getActivities(Long tripId);
}