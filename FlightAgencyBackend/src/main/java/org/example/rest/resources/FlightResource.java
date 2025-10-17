package org.example.rest.resources;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.example.models.Flight;
import org.example.Service.FlightService;
import org.example.repositories.FlightRepository;

import java.util.List;

@Path("/flights")
public class FlightResource {
    private final FlightService flightService;

    public FlightResource() {
        // Initialize with repository
        this.flightService = new FlightService(new FlightRepository());
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllFlights() {
        try {
            List<Flight> flights = flightService.getAllFlights();
            return Response.ok(flights).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getFlightById(@PathParam("id") int id) {
        try {
            // Use the correct method name that matches your FlightService implementation
            Flight flight = flightService.findById(id);
            if (flight == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            return Response.ok(flight).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response addFlight(Flight flight) {
        try {
            // Use the correct method name that matches your FlightService implementation
            flightService.addFlight(flight);
            return Response.status(Response.Status.CREATED).entity(flight).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response updateFlight(@PathParam("id") int id, Flight flight) {
        try {
            flight.setId(id);
            flightService.updateFlight(flight);
            return Response.ok(flight).build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }

    @DELETE
    @Path("/{id}")
    public Response deleteFlight(@PathParam("id") int id) {
        try {
            flightService.deleteFlight(id);
            return Response.noContent().build();
        } catch (Exception e) {
            return Response.serverError().entity(e.getMessage()).build();
        }
    }
}