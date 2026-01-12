package com.smartparking.repository;

import com.smartparking.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Vehicle entity.
 */
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    /**
     * Find vehicle by vehicle number.
     * @param vehicleNumber the vehicle number
     * @return optional vehicle
     */
    Optional<Vehicle> findByVehicleNumber(String vehicleNumber);
}
