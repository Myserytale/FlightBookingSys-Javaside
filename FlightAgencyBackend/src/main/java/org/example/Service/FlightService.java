package org.example.Service;

import org.example.models.Flight;
import org.example.repositories.FlightRepository;

import java.sql.SQLException;
import java.util.List;

public class FlightService {
    private final FlightRepository flightRepository;

    public FlightService(FlightRepository flightRepository) {
        this.flightRepository = flightRepository;
    }

    public List<Flight> getAllFlights() {
        return flightRepository.findAll();
    }

    public void addFlight(Flight flight) {
        flightRepository.save(flight);
    }

    public void updateFlight(Flight updatedFlight) throws SQLException {
        flightRepository.update(updatedFlight); // Corrected method name
    }

    public void deleteFlight(int flightId) throws SQLException {
        flightRepository.delete(flightId); // Corrected method name
    }

    public Flight findById(int id) throws SQLException {
        return flightRepository.findById(id);
    }
}