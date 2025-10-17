package org.example.controller;

import org.example.models.Flight;
import org.example.service.FlightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService flightService;

    @GetMapping
    public List<Flight> getAllFlights() throws SQLException {
        return flightService.getAllFlights();
    }

    @PostMapping
    public void addFlight(@RequestBody Flight flight) throws SQLException {
        flightService.addFlight(flight);
    }
}