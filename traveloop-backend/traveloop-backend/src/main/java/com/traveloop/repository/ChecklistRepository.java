package com.traveloop.repository;

import com.traveloop.entity.Checklist;
import com.traveloop.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChecklistRepository extends JpaRepository<Checklist, Long> {

    List<Checklist> findByTrip(Trip trip);
}