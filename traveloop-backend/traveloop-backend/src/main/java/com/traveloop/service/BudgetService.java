package com.traveloop.service;

import com.traveloop.dto.BudgetRequest;
import com.traveloop.entity.Budget;

public interface BudgetService {

    Budget createBudget(BudgetRequest request);

    Budget addExpense(Long tripId, Double amount);

    Budget getBudget(Long tripId);
}