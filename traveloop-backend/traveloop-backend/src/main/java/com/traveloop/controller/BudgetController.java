package com.traveloop.controller;

import com.traveloop.dto.BudgetRequest;
import com.traveloop.entity.Budget;
import com.traveloop.service.BudgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/budget")
public class BudgetController {

    @Autowired
    private BudgetService budgetService;

    // Create Budget
    @PostMapping
    public Budget createBudget(@RequestBody BudgetRequest request) {
        return budgetService.createBudget(request);
    }

    // Add Expense
    @PutMapping("/expense/{tripId}/{amount}")
    public Budget addExpense(@PathVariable Long tripId,
                             @PathVariable Double amount) {
        return budgetService.addExpense(tripId, amount);
    }

    // Get Budget
    @GetMapping("/{tripId}")
    public Budget getBudget(@PathVariable Long tripId) {
        return budgetService.getBudget(tripId);
    }
}