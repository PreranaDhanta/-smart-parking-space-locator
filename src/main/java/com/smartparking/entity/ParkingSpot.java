package com.smartparking.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

/**
 * Entity representing a parking spot in the system.
 */
@Entity
@Table(name = "parking_spots")
public class ParkingSpot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotNull(message = "Spot number is required")
    private String spotNumber;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Spot type is required")
    private SpotType type;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Status is required")
    private SpotStatus status;

    // Constructors
    public ParkingSpot() {}

    public ParkingSpot(String spotNumber, SpotType type, SpotStatus status) {
        this.spotNumber = spotNumber;
        this.type = type;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSpotNumber() {
        return spotNumber;
    }

    public void setSpotNumber(String spotNumber) {
        this.spotNumber = spotNumber;
    }

    public SpotType getType() {
        return type;
    }

    public void setType(SpotType type) {
        this.type = type;
    }

    public SpotStatus getStatus() {
        return status;
    }

    public void setStatus(SpotStatus status) {
        this.status = status;
    }

    // Enums
    public enum SpotType {
        CAR, BIKE
    }

    public enum SpotStatus {
        AVAILABLE, OCCUPIED
    }
}
