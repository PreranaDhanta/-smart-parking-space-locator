package com.smartparking.dto;

import com.smartparking.entity.Vehicle;

/**
 * DTO for parking request.
 */
public class ParkingRequest {

    private String vehicleNumber;
    private Vehicle.VehicleType vehicleType;

    // Constructors
    public ParkingRequest() {}

    public ParkingRequest(String vehicleNumber, Vehicle.VehicleType vehicleType) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    // Getters and Setters
    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public void setVehicleNumber(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    public Vehicle.VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Vehicle.VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }
}
