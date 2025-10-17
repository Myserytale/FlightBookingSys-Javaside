package org.example.repositories;

import org.example.models.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightRepository {
    private static final String URL = "jdbc:sqlite:travel_agency.db";

    public List<Flight> getAllFlights() throws SQLException {
        List<Flight> flights = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(URL);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM Flights")) {
            while (resultSet.next()) {
                Flight flight = new Flight();
                flight.setId(resultSet.getInt("Id"));
                flight.setDestination(resultSet.getString("Destination"));
                flight.setDepartureTime(resultSet.getString("DepartureTime"));
                flight.setAirport(resultSet.getString("Airport"));
                flight.setAvailableSeats(resultSet.getInt("AvailableSeats"));
                flights.add(flight);
            }
        }
        return flights;
    }

    public void addFlight(Flight flight) throws SQLException {
        String sql = "INSERT INTO Flights (Destination, DepartureTime, Airport, AvailableSeats) VALUES (?, ?, ?, ?)";
        try (Connection connection = DriverManager.getConnection(URL);
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, flight.getDestination());
            statement.setString(2, flight.getDepartureTime());
            statement.setString(3, flight.getAirport());
            statement.setInt(4, flight.getAvailableSeats());
            statement.executeUpdate();
        }
    }

    // Add more methods for other CRUD operations as needed
}
