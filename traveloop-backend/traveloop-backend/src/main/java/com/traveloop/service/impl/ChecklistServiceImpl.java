package com.traveloop.service.impl;

import com.traveloop.dto.ChecklistRequest;
import com.traveloop.entity.Checklist;
import com.traveloop.entity.Trip;
import com.traveloop.repository.ChecklistRepository;
import com.traveloop.repository.TripRepository;
import com.traveloop.service.ChecklistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChecklistServiceImpl implements ChecklistService {

    @Autowired
    private ChecklistRepository checklistRepository;

    @Autowired
    private TripRepository tripRepository;

    @Override
    public Checklist addItem(ChecklistRequest request) {

        Trip trip = tripRepository.findById(request.getTripId())
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        Checklist item = new Checklist();
        item.setTrip(trip);
        item.setItem(request.getItem());
        item.setIsDone(false);

        return checklistRepository.save(item);
    }

    @Override
    public List<Checklist> getItems(Long tripId) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        return checklistRepository.findByTrip(trip);
    }

    @Override
    public Checklist markDone(Long id) {

        Checklist item = checklistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found"));

        item.setIsDone(true);

        return checklistRepository.save(item);
    }
}