package com.kanha.coldtrack;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.Instant;

@Entity
public class Reading {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Zone zone;

    @Column(nullable = false)
    private Double temperatureC;

    @Column(nullable = false)
    private Instant recordedAt;

    // JPA uses this empty constructor to rebuild objects from database rows
    protected Reading() {
    }

    // your code uses this one to create a new reading
    public Reading(Zone zone, Double temperatureC, Instant recordedAt) {
        this.zone = zone;
        this.temperatureC = temperatureC;
        this.recordedAt = recordedAt;
    }

    public Long getId() { return id; }
    public Zone getZone() { return zone; }
    public Double getTemperatureC() { return temperatureC; }
    public Instant getRecordedAt() { return recordedAt; }
}