package com.traveloop.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "activities")
@Data
public class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String location;

    private LocalDateTime time;

    private String description;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;
}