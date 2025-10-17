package org.example;

import org.example.Service.FlightService;
import org.example.Service.TicketService;
import org.example.Service.UserService;
import org.example.Controller.FlightsController;
import org.example.repositories.FlightRepository;
import org.example.repositories.TicketRepository;
import org.example.repositories.UserRepository;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class MainFX extends Application {
    private FlightsController flightsController;

    @Override
    public void start(Stage stage) {
        try {
            int serverPort = 5000; // Default port
            if (getParameters().getRaw().size() > 0) {
                serverPort = Integer.parseInt(getParameters().getRaw().get(0)); // Get port from arguments
            }

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/flights.fxml"));
            Parent root = loader.load();

            flightsController = loader.getController();

            FlightRepository flightRepository = new FlightRepository();
            TicketRepository ticketRepository = new TicketRepository();
            UserRepository userRepository = new UserRepository();

            FlightService flightService = new FlightService(flightRepository);
            TicketService ticketService = new TicketService(ticketRepository);
            UserService userService = new UserService(userRepository);

            flightsController.setService(flightService, ticketService, userService, serverPort);

            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle("Flights Management");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace(); // Log the full stack trace for debugging
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText("Error while starting the app: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @Override
    public void stop() {
        if (flightsController != null) {
            flightsController.stop();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}