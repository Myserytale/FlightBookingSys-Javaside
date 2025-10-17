package org.example.Service;

import org.example.models.Ticket;
import org.example.repositories.TicketRepository;

import java.sql.SQLException;
import java.util.List;

public class TicketService {
    private final TicketRepository ticketRepository;

    public TicketService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public List<Ticket> getAllTickets() throws SQLException {
        return ticketRepository.findAll(); // Corrected method name
    }

    public void addTicket(Ticket ticket) throws SQLException {
        ticketRepository.save(ticket); // Corrected method name
    }

    public void updateTicket(Ticket ticket) throws SQLException {
        ticketRepository.update(ticket); // Corrected method name
    }

    public void deleteTicket(int id) throws SQLException {
        ticketRepository.delete(id); // Corrected method name
    }

    public Ticket findByID(int id) throws SQLException {
        return ticketRepository.findById(id);
    }
}