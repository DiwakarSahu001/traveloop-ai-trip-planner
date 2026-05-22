package com.traveloop.dto;

import lombok.Data;

@Data
public class BudgetRequest {

    private Long tripId;
    private Double totalBudget;
}
