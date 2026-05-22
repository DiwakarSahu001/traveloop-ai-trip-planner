package com.traveloop.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ActivityRequest {

    private Long tripId;
    private String title;
    private String location;
    private LocalDateTime time;
    private String description;
}