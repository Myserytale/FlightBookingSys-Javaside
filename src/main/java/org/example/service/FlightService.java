package org.example.service;

import org.example.models.Flight;
import org.example.repositories.FlightRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class FlightService {
    private FlightRepository flightRepository = new FlightRepository();

    public List<Flight> getAllFlights() throws SQLException {
        return flightRepository.getAllFlights();
    }

    public void addFlight(Flight flight) throws SQLException {
        flightRepository.addFlight(flight);
    }
}