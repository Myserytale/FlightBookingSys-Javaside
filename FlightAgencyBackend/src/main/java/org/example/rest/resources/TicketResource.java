package org.example.rest.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.models.Flight;
import org.example.models.Ticket;
import org.example.Service.FlightService;
import org.example.Service.TicketService;
import org.example.repositories.FlightRepository;
import org.example.repositories.TicketRepository;

@Path("/tickets")
public class TicketResource {
    private final TicketService ticketService;
    private final FlightService flightService;

    public TicketResource() {
        // Initialize services with repositories
        this.ticketService = new TicketService(new TicketRepository());
        this.flightService = new FlightService(new FlightRepository());
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllTickets() {
        try {
            return Response.ok(ticketService.getAllTickets()).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getTicketById(@PathParam("id") int id) {
        try {
            Ticket ticket = ticketService.findByID(id);
            if (ticket == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            return Response.ok(ticket).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @POST
    @Path("/purchase")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response purchaseTickets(Ticket ticket) {
        try {
            // Validate request
            if (ticket.getFlightId() <= 0 || ticket.getNumberOfSeats() <= 0) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Invalid flight ID or number of seats").build();
            }

            // Check flight exists and has enough available seats
            Flight flight = flightService.findById(ticket.getFlightId());
            if (flight == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("Flight not found").build();
            }

            if (flight.getAvailableSeats() < ticket.getNumberOfSeats()) {
                return Response.status(Response.Status.BAD_REQUEST)
                        .entity("Not enough seats available").build();
            }

            // Update available seats on flight
            flight.setAvailableSeats(flight.getAvailableSeats() - ticket.getNumberOfSeats());
            flightService.updateFlight(flight);

            // Save ticket
            ticketService.addTicket(ticket);

            return Response.status(Response.Status.CREATED).entity(ticket).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }
}