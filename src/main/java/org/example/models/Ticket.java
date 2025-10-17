package org.example.models;

public class Ticket {
    private int id;
    private int flightId;
    private String customerName;
    private String touristNames;
    private String customerAddress;
    private int numberOfSeats;

    public Ticket(int id, int flightId, String customerName, String touristNames, String customerAddress, int numberOfSeats) {
        this.id = id;
        this.flightId = flightId;
        this.customerName = customerName;
        this.touristNames = touristNames;
        this.customerAddress = customerAddress;
        this.numberOfSeats = numberOfSeats;
    }

    // Getters and Setters
}

