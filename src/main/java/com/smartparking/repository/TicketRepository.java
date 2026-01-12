package com.smartparking.repository;

import com.smartparking.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository interface for Ticket entity.
 */
@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    /**
     * Find ticket by vehicle number and exit time is null (active ticket).
     * @param vehicleNumber the vehicle number
     * @return optional ticket
     */
    Optional<Ticket> findByVehicleNumberAndExitTimeIsNull(String vehicleNumber);
}
