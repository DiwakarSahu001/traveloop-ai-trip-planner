package com.traveloop.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class TripRequest {

    private String title;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private Double budget;
}