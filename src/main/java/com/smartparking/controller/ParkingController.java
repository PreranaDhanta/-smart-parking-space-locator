package com.smartparking.controller;

import com.smartparking.dto.ParkingRequest;
import com.smartparking.dto.ParkingResponse;
import com.smartparking.entity.ParkingSpot;
import com.smartparking.entity.Ticket;
import com.smartparking.service.ParkingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for parking operations.
 */
@RestController
@RequestMapping("/api/parking")
@Tag(name = "Parking API", description = "APIs for parking operations")
public class ParkingController {

    @Autowired
    private ParkingService parkingService;

    /**
     * Get all available parking spots.
     * @return list of available spots
     */
    @GetMapping("/available")
    @Operation(summary = "Get available parking spots")
    public ResponseEntity<List<ParkingSpot>> getAvailableSpots() {
        List<ParkingSpot> spots = parkingService.getAvailableSpots();
        return ResponseEntity.ok(spots);
    }

    /**
     * Park a vehicle.
     * @param request the parking request
     * @return parking response
     */
    @PostMapping("/park")
    @Operation(summary = "Park a vehicle")
    public ResponseEntity<ParkingResponse> parkVehicle(@RequestBody ParkingRequest request) {
        try {
            Ticket ticket = parkingService.parkVehicle(request.getVehicleNumber(), request.getVehicleType());
            ParkingResponse response = new ParkingResponse("Vehicle parked successfully", ticket);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ParkingResponse response = new ParkingResponse("Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * Unpark a vehicle.
     * @param vehicleNumber the vehicle number
     * @return parking response
     */
    @PostMapping("/unpark/{vehicleNumber}")
    @Operation(summary = "Unpark a vehicle")
    public ResponseEntity<ParkingResponse> unparkVehicle(@PathVariable String vehicleNumber) {
        try {
            Ticket ticket = parkingService.unparkVehicle(vehicleNumber);
            ParkingResponse response = new ParkingResponse("Vehicle unparked successfully", ticket);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            ParkingResponse response = new ParkingResponse("Error: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    /**
     * Get parking status.
     * @return list of all spots with status
     */
    @GetMapping("/status")
    @Operation(summary = "Get parking status")
    public ResponseEntity<List<ParkingSpot>> getParkingStatus() {
        List<ParkingSpot> spots = parkingService.getParkingStatus();
        return ResponseEntity.ok(spots);
    }
}
