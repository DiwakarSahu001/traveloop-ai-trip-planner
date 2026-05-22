package com.traveloop.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "checklists")
@Data
public class Checklist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String item;

    private Boolean isDone = false;

    @ManyToOne
    @JoinColumn(name = "trip_id")
    private Trip trip;
}