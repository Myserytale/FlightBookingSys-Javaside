package org.example.repositories;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.models.Ticket;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketRepository {
    private static final Logger logger = LogManager.getLogger(TicketRepository.class);

    public void save(Ticket ticket) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(ticket);
            transaction.commit();
            logger.info("Ticket saved for customer: {}", ticket.getCustomerName());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error saving ticket", e);
        }
    }

    public List<Ticket> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Ticket", Ticket.class).list();
        } catch (Exception e) {
            logger.error("Error fetching all tickets", e);
            return List.of();
        }
    }

    public Ticket findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Ticket.class, id);
        } catch (Exception e) {
            logger.error("Error fetching ticket by ID", e);
            return null;
        }
    }

    public void update(Ticket ticket) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(ticket);
            transaction.commit();
            logger.info("Ticket updated for customer: {}", ticket.getCustomerName());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error updating ticket", e);
        }
    }

    public void delete(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Ticket ticket = session.get(Ticket.class, id);
            if (ticket != null) {
                session.delete(ticket);
                logger.info("Ticket deleted for customer: {}", ticket.getCustomerName());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error deleting ticket", e);
        }
    }
}


//
//public class TicketRepository {
//    private static final Logger logger = LogManager.getLogger(TicketRepository.class);
//    private static final String CONNECTION_STRING = "jdbc:sqlite:C:/Users/vboxuser/source/repos/mpp-cs-ubbcluj/project-c-Myserytale/FlightAgency/bin/Debug/net9.0-windows/travel_agency.db";
//
//    private Connection getConnection() throws SQLException {
//        return DriverManager.getConnection(CONNECTION_STRING);
//    }
//
//    public List<Ticket> getAllTickets() throws SQLException {
//        logger.info("Getting all tickets");
//        List<Ticket> tickets = new ArrayList<>();
//        String query = "SELECT * FROM Tickets";
//        try (Connection connection = getConnection();
//             Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery(query)) {
//            while (resultSet.next()) {
//                tickets.add(new Ticket(
//                        resultSet.getInt("id"),
//                        resultSet.getInt("flightId"), // Ensure this matches the expected type in the Ticket constructor
//                        resultSet.getString("customerName"),
//                        resultSet.getString("touristNames"),
//                        resultSet.getString("customerAddress"),
//                        resultSet.getInt("numberOfSeats")
//                ));
//            }
//        }
//        logger.info("Total tickets found: {}", tickets.size());
//        return tickets;
//    }
//
//    public void addTicket(Ticket ticket) throws SQLException {
//        logger.info("Adding ticket for customer: {}", ticket.getCustomerName());
//        String query = "INSERT INTO Tickets (customerName,flightId, touristNames, customerAddress, numberOfSeats) VALUES (?, ?, ?, ?, ?)";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, ticket.getCustomerName());
//            statement.setString(2, ticket.getTouristNames());
//            statement.setString(3, ticket.getCustomerAddress());
//            statement.setInt(4, ticket.getNumberOfSeats());
//            statement.setInt(5, ticket.getFlightId());
//            statement.executeUpdate();
//        }
//        logger.info("Ticket added for customer: {}", ticket.getCustomerName());
//    }
//
//
//    public void updateTicket(Ticket ticket) throws SQLException {
//        logger.info("Updating ticket for customer: {}", ticket.getCustomerName());
//        String query = "UPDATE Tickets SET customerName = ?, touristNames = ?, customerAddress = ?, numberOfSeats = ?, flightId = ? WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, ticket.getCustomerName());
//            statement.setString(2, ticket.getTouristNames());
//            statement.setString(3, ticket.getCustomerAddress());
//            statement.setInt(4, ticket.getNumberOfSeats());
//            statement.setInt(5, ticket.getFlightId());
//            statement.setInt(6, ticket.getId());
//            statement.executeUpdate();
//        }
//        logger.info("Ticket updated for customer: {}", ticket.getCustomerName());
//    }
//
//
//    public void deleteTicket(int id) throws SQLException {
//        logger.info("Deleting ticket with ID: {}", id);
//        String query = "DELETE FROM Tickets WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setInt(1, id);
//            statement.executeUpdate();
//        }
//        logger.info("Ticket deleted with ID: {}", id);
//    }
//}