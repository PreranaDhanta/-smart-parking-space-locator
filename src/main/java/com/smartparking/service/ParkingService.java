package com.smartparking.service;

import com.smartparking.entity.ParkingSpot;
import com.smartparking.entity.Ticket;
import com.smartparking.entity.Vehicle;
import com.smartparking.repository.ParkingSpotRepository;
import com.smartparking.repository.TicketRepository;
import com.smartparking.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Service class for parking operations.
 */
@Service
public class ParkingService {

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private TicketRepository ticketRepository;

    /**
     * Get all available parking spots.
     * @return list of available parking spots
     */
    public List<ParkingSpot> getAvailableSpots() {
        return parkingSpotRepository.findByStatus(ParkingSpot.SpotStatus.AVAILABLE);
    }

    /**
     * Park a vehicle by assigning an available spot and creating a ticket.
     * @param vehicleNumber the vehicle number
     * @param vehicleType the vehicle type
     * @return the created ticket
     * @throws Exception if no spot available or vehicle already parked
     */
    @Transactional
    public Ticket parkVehicle(String vehicleNumber, Vehicle.VehicleType vehicleType) throws Exception {
        // Check if vehicle is already parked
        Optional<Ticket> existingTicket = ticketRepository.findByVehicleNumberAndExitTimeIsNull(vehicleNumber);
        if (existingTicket.isPresent()) {
            throw new Exception("Vehicle is already parked");
        }

        // Find available spot for the vehicle type
        List<ParkingSpot> availableSpots = parkingSpotRepository.findByTypeAndStatus(ParkingSpot.SpotType.valueOf(vehicleType.name()), ParkingSpot.SpotStatus.AVAILABLE);
        if (availableSpots.isEmpty()) {
            throw new Exception("No available parking spots for " + vehicleType);
        }

        ParkingSpot spot = availableSpots.get(0);
        spot.setStatus(ParkingSpot.SpotStatus.OCCUPIED);
        parkingSpotRepository.save(spot);

        // Create or get vehicle
        Vehicle vehicle = vehicleRepository.findByVehicleNumber(vehicleNumber)
                .orElse(new Vehicle(vehicleNumber, vehicleType));
        vehicleRepository.save(vehicle);

        // Create ticket
        Ticket ticket = new Ticket(vehicleNumber, spot, LocalDateTime.now());
        return ticketRepository.save(ticket);
    }

    /**
     * Unpark a vehicle by freeing the spot and closing the ticket.
     * @param vehicleNumber the vehicle number
     * @return the closed ticket
     * @throws Exception if vehicle not found or not parked
     */
    @Transactional
    public Ticket unparkVehicle(String vehicleNumber) throws Exception {
        Optional<Ticket> ticketOpt = ticketRepository.findByVehicleNumberAndExitTimeIsNull(vehicleNumber);
        if (ticketOpt.isEmpty()) {
            throw new Exception("Vehicle not found or not parked");
        }

        Ticket ticket = ticketOpt.get();
        ticket.setExitTime(LocalDateTime.now());
        ticketRepository.save(ticket);

        ParkingSpot spot = ticket.getParkingSpot();
        spot.setStatus(ParkingSpot.SpotStatus.AVAILABLE);
        parkingSpotRepository.save(spot);

        return ticket;
    }

    /**
     * Get parking status including all spots and their status.
     * @return list of all parking spots
     */
    public List<ParkingSpot> getParkingStatus() {
        return parkingSpotRepository.findAll();
    }
}
