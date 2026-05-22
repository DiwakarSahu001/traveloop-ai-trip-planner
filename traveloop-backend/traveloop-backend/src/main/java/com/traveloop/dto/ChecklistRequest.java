package com.traveloop.dto;

import lombok.Data;

@Data
public class ChecklistRequest {

    private Long tripId;
    private String item;
}