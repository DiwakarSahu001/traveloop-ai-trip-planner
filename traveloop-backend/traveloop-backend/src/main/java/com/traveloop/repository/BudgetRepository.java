package com.traveloop.repository;

import com.traveloop.entity.Budget;
import com.traveloop.entity.Trip;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BudgetRepository extends JpaRepository<Budget, Long> {

    Optional<Budget> findByTrip(Trip trip);
}