package com.smartparking.repository;

import com.smartparking.entity.ParkingSpot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository interface for ParkingSpot entity.
 */
@Repository
public interface ParkingSpotRepository extends JpaRepository<ParkingSpot, Long> {

    /**
     * Find parking spots by status.
     * @param status the status of the parking spot
     * @return list of parking spots with the given status
     */
    List<ParkingSpot> findByStatus(ParkingSpot.SpotStatus status);

    /**
     * Find parking spots by type and status.
     * @param type the type of the parking spot
     * @param status the status of the parking spot
     * @return list of parking spots with the given type and status
     */
    List<ParkingSpot> findByTypeAndStatus(ParkingSpot.SpotType type, ParkingSpot.SpotStatus status);
}
