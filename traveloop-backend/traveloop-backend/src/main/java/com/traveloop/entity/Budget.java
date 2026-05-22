package com.traveloop.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "budgets")
@Data
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double totalBudget;

    private Double spentAmount = 0.0;

    private Double remainingAmount = 0.0;

    @OneToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;
}