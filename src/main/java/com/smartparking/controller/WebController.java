package com.smartparking.controller;

import com.smartparking.entity.ParkingSpot;
import com.smartparking.service.ParkingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Web Controller for Thymeleaf UI.
 */
@Controller
public class WebController {

    @Autowired
    private ParkingService parkingService;

    /**
     * Home page showing available spots.
     */
    @GetMapping("/")
    public String home(Model model) {
        List<ParkingSpot> availableSpots = parkingService.getAvailableSpots();
        model.addAttribute("availableSpots", availableSpots);
        return "index";
    }

    /**
     * Park vehicle form.
     */
    @GetMapping("/park")
    public String parkForm() {
        return "park";
    }

    /**
     * Handle park vehicle.
     */
    @PostMapping("/park")
    public String parkVehicle(@RequestParam String vehicleNumber, @RequestParam String vehicleType, Model model) {
        try {
            parkingService.parkVehicle(vehicleNumber, com.smartparking.entity.Vehicle.VehicleType.valueOf(vehicleType.toUpperCase()));
            model.addAttribute("message", "Vehicle parked successfully!");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return home(model);
    }

    /**
     * Unpark vehicle form.
     */
    @GetMapping("/unpark")
    public String unparkForm() {
        return "unpark";
    }

    /**
     * Handle unpark vehicle.
     */
    @PostMapping("/unpark")
    public String unparkVehicle(@RequestParam String vehicleNumber, Model model) {
        try {
            parkingService.unparkVehicle(vehicleNumber);
            model.addAttribute("message", "Vehicle unparked successfully!");
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return home(model);
    }

    /**
     * Parking status page.
     */
    @GetMapping("/status")
    public String status(Model model) {
        List<ParkingSpot> allSpots = parkingService.getParkingStatus();
        model.addAttribute("allSpots", allSpots);
        return "status";
    }
}
