package com.traveloop.service.impl;

import com.traveloop.dto.BudgetRequest;
import com.traveloop.entity.Budget;
import com.traveloop.entity.Trip;
import com.traveloop.repository.BudgetRepository;
import com.traveloop.repository.TripRepository;
import com.traveloop.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BudgetServiceImpl implements BudgetService {

    @Autowired
    private BudgetRepository budgetRepository;

    @Autowired
    private TripRepository tripRepository;

    @Override
    public Budget createBudget(BudgetRequest request) {

        Trip trip = tripRepository.findById(request.getTripId())
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        Budget budget = new Budget();
        budget.setTrip(trip);
        budget.setTotalBudget(request.getTotalBudget());
        budget.setSpentAmount(0.0);
        budget.setRemainingAmount(request.getTotalBudget());

        return budgetRepository.save(budget);
    }

    @Override
    public Budget addExpense(Long tripId, Double amount) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        Budget budget = budgetRepository.findByTrip(trip)
                .orElseThrow(() -> new RuntimeException("Budget not found"));

        budget.setSpentAmount(budget.getSpentAmount() + amount);
        budget.setRemainingAmount(budget.getTotalBudget() - budget.getSpentAmount());

        return budgetRepository.save(budget);
    }

    @Override
    public Budget getBudget(Long tripId) {

        Trip trip = tripRepository.findById(tripId)
                .orElseThrow(() -> new RuntimeException("Trip not found"));

        return budgetRepository.findByTrip(trip)
                .orElseThrow(() -> new RuntimeException("Budget not found"));
    }
}