package org.example.models;


import jakarta.persistence.*;

@Entity
@Table(name = "Tickets")
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(name = "FlightId")
    private int flightId;
    @Column(name = "CustomerName")
    private String customerName;
    @Column(name = "TouristNames")
    private String touristNames;
    @Column(name = "CustomerAddress")
    private String customerAddress;
    @Column(name = "NumberOfSeats")
    private int numberOfSeats;

    public Ticket() {}

    public Ticket(int id, int flightId, String customerName, String touristNames, String customerAddress, int numberOfSeats) {
        this.id = id;
        this.flightId = flightId;
        this.customerName = customerName;
        this.touristNames = touristNames;
        this.customerAddress = customerAddress;
        this.numberOfSeats = numberOfSeats;

    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getTouristNames() {
        return touristNames;
    }

    public void setTouristName(String touristName) {
        this.touristNames = touristName;
    }

    public String getCustomerAddress() {
        return customerAddress;
    }

    public void setCustomerAddress(String customerAddress) {
        this.customerAddress = customerAddress;
    }

    public int getNumberOfSeats() {
        return numberOfSeats;
    }

    public void setNumberOfSeats(int numberOfSeats) {
        this.numberOfSeats = numberOfSeats;
    }

    public int getFlightId() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId = flightId;
    }
}