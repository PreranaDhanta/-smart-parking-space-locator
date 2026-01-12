package com.smartparking;

import com.smartparking.entity.ParkingSpot;
import com.smartparking.repository.ParkingSpotRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * Component to initialize sample data on application startup.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ParkingSpotRepository parkingSpotRepository;

    @Override
    public void run(String... args) throws Exception {
        // Initialize sample parking spots if none exist
        if (parkingSpotRepository.count() == 0) {
            // Add 10 car spots
            for (int i = 1; i <= 10; i++) {
                ParkingSpot spot = new ParkingSpot("C" + i, ParkingSpot.SpotType.CAR, ParkingSpot.SpotStatus.AVAILABLE);
                parkingSpotRepository.save(spot);
            }
            // Add 5 bike spots
            for (int i = 1; i <= 5; i++) {
                ParkingSpot spot = new ParkingSpot("B" + i, ParkingSpot.SpotType.BIKE, ParkingSpot.SpotStatus.AVAILABLE);
                parkingSpotRepository.save(spot);
            }
        }
    }
}
