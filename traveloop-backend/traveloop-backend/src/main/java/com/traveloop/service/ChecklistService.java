package com.traveloop.service;

import com.traveloop.dto.ChecklistRequest;
import com.traveloop.entity.Checklist;

import java.util.List;

public interface ChecklistService {

    Checklist addItem(ChecklistRequest request);

    List<Checklist> getItems(Long tripId);

    Checklist markDone(Long id);
}