package com.traveloop.controller;

import com.traveloop.dto.ChecklistRequest;
import com.traveloop.entity.Checklist;
import com.traveloop.service.ChecklistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/checklist")
public class ChecklistController {

    @Autowired
    private ChecklistService checklistService;

    // Add item
    @PostMapping
    public Checklist addItem(@RequestBody ChecklistRequest request) {
        return checklistService.addItem(request);
    }

    // Get items
    @GetMapping("/{tripId}")
    public List<Checklist> getItems(@PathVariable Long tripId) {
        return checklistService.getItems(tripId);
    }

    // Mark done
    @PutMapping("/done/{id}")
    public Checklist markDone(@PathVariable Long id) {
        return checklistService.markDone(id);
    }
}