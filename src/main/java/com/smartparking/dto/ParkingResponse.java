package com.smartparking.dto;

import com.smartparking.entity.Ticket;

/**
 * DTO for parking response.
 */
public class ParkingResponse {

    private String message;
    private Ticket ticket;

    // Constructors
    public ParkingResponse() {}

    public ParkingResponse(String message) {
        this.message = message;
    }

    public ParkingResponse(String message, Ticket ticket) {
        this.message = message;
        this.ticket = ticket;
    }

    // Getters and Setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
}
