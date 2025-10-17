package org.example.repositories;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.models.Flight;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class FlightRepository {
    private static final Logger logger = LogManager.getLogger(FlightRepository.class);

    public void save(Flight flight) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(flight);
            transaction.commit();
            logger.info("Flight saved: {}", flight.getDestination());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error saving flight", e);
        }
    }

    public List<Flight> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Flight", Flight.class).list();
        } catch (Exception e) {
            logger.error("Error fetching all flights", e);
            return List.of();
        }
    }

    public Flight findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Flight.class, id);
        } catch (Exception e) {
            logger.error("Error fetching flight by ID", e);
            return null;
        }
    }

    public void update(Flight flight) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(flight);
            transaction.commit();
            logger.info("Flight updated: {}", flight.getDestination());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error updating flight", e);
        }
    }

    public void delete(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Flight flight = session.get(Flight.class, id);
            if (flight != null) {
                session.delete(flight);
                logger.info("Flight deleted: {}", flight.getDestination());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error deleting flight", e);
        }
    }
}

//public class FlightRepository {
//    private static final Logger logger = LogManager.getLogger(FlightRepository.class);
//    private static final String CONNECTION_STRING = "jdbc:sqlite:C:/Users/vboxuser/source/repos/mpp-cs-ubbcluj/project-c-Myserytale/FlightAgency/bin/Debug/net9.0-windows/travel_agency.db";
//
//    private Connection getConnection() throws SQLException {
//        return DriverManager.getConnection(CONNECTION_STRING);
//    }
//
//    public Flight getFlightById(int id) throws SQLException {
//        logger.info("Getting flight by ID: {}", id);
//        String query = "SELECT * FROM Flights WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setInt(1, id);
//            try (ResultSet resultSet = statement.executeQuery()) {
//                if (resultSet.next()) {
//                    logger.info("Flight found: {}", resultSet.getString("destination"));
//                    return new Flight(resultSet.getInt("id"), resultSet.getString("destination"), resultSet.getString("departureTime"), resultSet.getString("airport"), resultSet.getInt("availableSeats"));
//                }
//            }
//        }
//        logger.warn("Flight not found with ID: {}", id);
//        return null;
//    }
//
//    public List<Flight> getAllFlights() throws SQLException {
//        logger.info("Getting all flights");
//        List<Flight> flights = new ArrayList<>();
//        String query = "SELECT * FROM Flights";
//        try (Connection connection = getConnection();
//             Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery(query)) {
//            while (resultSet.next()) {
//                flights.add(new Flight(resultSet.getInt("id"), resultSet.getString("destination"), resultSet.getString("departureTime"), resultSet.getString("airport"), resultSet.getInt("availableSeats")));
//            }
//        }
//        logger.info("Total flights found: {}", flights.size());
//        return flights;
//    }
//
//    public void addFlight(Flight flight) throws SQLException {
//        logger.info("Adding flight: {}", flight.getDestination());
//        String query = "INSERT INTO Flights (destination, departureTime, airport, availableSeats) VALUES (?, ?, ?, ?)";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, flight.getDestination());
//            statement.setString(2, flight.getDepartureTime());
//            statement.setString(3, flight.getAirport());
//            statement.setInt(4, flight.getAvailableSeats());
//            statement.executeUpdate();
//        }
//        logger.info("Flight added: {}", flight.getDestination());
//    }
//
//    public void updateFlight(Flight flight) throws SQLException {
//        logger.info("Updating flight: {}", flight.getDestination());
//        String query = "UPDATE Flights SET destination = ?, departureTime = ?, airport = ?, availableSeats = ? WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, flight.getDestination());
//            statement.setString(2, flight.getDepartureTime());
//            statement.setString(3, flight.getAirport());
//            statement.setInt(4, flight.getAvailableSeats());
//            statement.setInt(5, flight.getId());
//            statement.executeUpdate();
//        }
//        logger.info("Flight updated: {}", flight.getDestination());
//    }
//
//    public void deleteFlight(int id) throws SQLException {
//        logger.info("Deleting flight with ID: {}", id);
//        String query = "DELETE FROM Flights WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setInt(1, id);
//            statement.executeUpdate();
//        }
//        logger.info("Flight deleted with ID: {}", id);
//    }
//
//    public List<Flight> findAll() {
//        try {
//            return getAllFlights();
//        } catch (SQLException e) {
//            logger.error("Error getting all flights", e);
//            return new ArrayList<>();
//        }
//    }
//
//    public void save(Flight flight) {
//        try {
//            addFlight(flight);
//        } catch (SQLException e) {
//            logger.error("Error adding flight", e);
//        }
//    }
//}