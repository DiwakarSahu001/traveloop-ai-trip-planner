package com.traveloop.repository;

import com.traveloop.entity.Activity;
import com.traveloop.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    List<Activity> findByTrip(Trip trip);
}