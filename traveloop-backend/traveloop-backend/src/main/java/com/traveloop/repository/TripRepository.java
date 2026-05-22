package com.traveloop.repository;

import com.traveloop.entity.Trip;
import com.traveloop.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TripRepository extends JpaRepository<Trip, Long> {

    List<Trip> findByUser(User user);
}