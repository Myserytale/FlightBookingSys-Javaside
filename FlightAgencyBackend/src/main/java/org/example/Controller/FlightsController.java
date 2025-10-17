package org.example.Controller;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.example.Service.TicketService;
import org.example.Service.UserService;
import org.example.models.Flight;
import org.example.Service.FlightService;
import org.example.models.Ticket;
import org.example.models.User;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.sql.SQLException;

public class FlightsController {
    @FXML
    private TableView<Flight> flightsTable;

    @FXML
    private TableView<Ticket> ticketsTable;
    @FXML
    private TableColumn<Ticket, Integer> ticketIdColumn;
    @FXML
    private TableColumn<Ticket, Integer> ticketFlightIdColumn;
    @FXML
    private TableColumn<Ticket, String> ticketUserColumn;
    @FXML
    private TableColumn<Ticket, String> ticketTouristColumn;
    @FXML
    private TableColumn<Ticket, String> ticketCustomerAddressColumn;
    @FXML
    private TableColumn<Ticket, Integer> ticketNumOfSeatsColumn;
    @FXML
    private TableView<User> usersTable;
    @FXML
    private TableColumn<User, Integer> userIdColumn;
    @FXML
    private TableColumn<User, String> userNameColumn;
    @FXML
    private TableColumn<User, String> userPassColumn;
    @FXML
    private TableColumn<Flight, Integer> flightIdColumn;
    @FXML
    private TableColumn<Flight, String> destinationColumn;
    @FXML
    private TableColumn<Flight, String> departureTimeColumn;
    @FXML
    private TableColumn<Flight, String> airportColumn;
    @FXML
    private TableColumn<Flight, Integer> availableSeatsColumn;
    @FXML
    private TextField flightIdField;
    @FXML
    private TextField destinationField;
    @FXML
    private TextField departureTimeField;
    @FXML
    private TextField airportField;
    @FXML
    private TextField availableSeatsField;

    private FlightService flightService;
    private TicketService ticketService;
    private UserService userService;
    private ObservableList<Flight> flightList = FXCollections.observableArrayList();
    private ObservableList<Ticket> ticketList = FXCollections.observableArrayList();
    private ObservableList<User> userList = FXCollections.observableArrayList();

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public void setService(FlightService flightService, TicketService ticketService, UserService userService, int serverport) throws SQLException {
        this.flightService = flightService;
        flightList.setAll(flightService.getAllFlights());
        flightsTable.setItems(flightList);

        this.ticketService = ticketService;
        ticketList.setAll(ticketService.getAllTickets());
        ticketsTable.setItems(ticketList);

        this.userService = userService;
        userList.setAll(userService.getAllUsers());
        usersTable.setItems(userList);

        startListeningForUpdates(serverport);
    }

    @FXML
    public void initialize() {
        flightIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        destinationColumn.setCellValueFactory(new PropertyValueFactory<>("destination"));
        departureTimeColumn.setCellValueFactory(new PropertyValueFactory<>("departureTime"));
        airportColumn.setCellValueFactory(new PropertyValueFactory<>("airport"));
        availableSeatsColumn.setCellValueFactory(new PropertyValueFactory<>("availableSeats"));

        ticketIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        ticketFlightIdColumn.setCellValueFactory(new PropertyValueFactory<>("flightId"));
        ticketUserColumn.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        ticketTouristColumn.setCellValueFactory(new PropertyValueFactory<>("touristNames"));
        ticketCustomerAddressColumn.setCellValueFactory(new PropertyValueFactory<>("customerAddress"));
        ticketNumOfSeatsColumn.setCellValueFactory(new PropertyValueFactory<>("numberOfSeats"));


        userIdColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        userPassColumn.setCellValueFactory(new PropertyValueFactory<>("password"));
    }

    private void startListeningForUpdates(int serverPort) {
        try {
            socket = new Socket("localhost", serverPort); // Use the dynamic port
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            out = new PrintWriter(socket.getOutputStream(), true);

            new Thread(() -> {
                try {
                    String message;
                    while ((message = in.readLine()) != null) {
                        handleServerMessage(message);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }).start();
        } catch (Exception e) {
            showAlert("Connection Error", "Failed to connect to the server.");
        }
    }

    private void handleServerMessage(String message) {
        // Example: Parse the message and update the flight list
        Platform.runLater(() -> {
            // Parse the message and update the ObservableList
            // Example: Add a new flight
            Flight updatedFlight = parseFlight(message);
            if (updatedFlight != null) {
                flightList.add(updatedFlight);
            }
        });
    }

    private Flight parseFlight(String message) {
        // Parse the message (e.g., JSON or plain text) into a Flight object
        // Example: Assuming the message is "id,destination,departureTime,airport,availableSeats"
        try {
            String[] parts = message.split(",");
            int id = Integer.parseInt(parts[0]);
            String destination = parts[1];
            String departureTime = parts[2];
            String airport = parts[3];
            int availableSeats = Integer.parseInt(parts[4]);
            return new Flight(id, destination, departureTime, airport, availableSeats);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @FXML
    private void handleAddFlight(ActionEvent event) {
        try {
            int id = Integer.parseInt(flightIdField.getText());
            String destination = destinationField.getText();
            String departureTime = departureTimeField.getText();
            String airport = airportField.getText();
            int availableSeats = Integer.parseInt(availableSeatsField.getText());
            Flight flight = new Flight(id, destination, departureTime, airport, availableSeats);
            flightService.addFlight(flight);
            flightList.add(flight);
            out.println("ADD_FLIGHT," + id + "," + destination + "," + departureTime + "," + airport + "," + availableSeats);
            clearFields();
        } catch (NumberFormatException e) {
            showAlert("Invalid input", "Please enter valid data.");
        }
    }

    @FXML
    private void handleRefresh() {
        // Reload the flight data from the service
        flightList.setAll(flightService.getAllFlights());
    }

    private void clearFields() {
        flightIdField.clear();
        destinationField.clear();
        departureTimeField.clear();
        airportField.clear();
        availableSeatsField.clear();
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
    @FXML
    public void stop() {
        try {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}