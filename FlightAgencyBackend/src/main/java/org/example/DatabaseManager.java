package org.example;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseManager {
    private static final Logger logger = LogManager.getLogger(DatabaseManager.class);
    private static final String CONNECTION_STRING = "jdbc:sqlite:C:/Users/Admin/source/repos/mpp-cs-ubbcluj/project-c-Myserytale/FlightAgency/bin/Debug/net9.0-windows/travel_agency.db";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(CONNECTION_STRING);
    }

    public static boolean validateUser(String username, String password) {
        String query = "SELECT COUNT(1) FROM Users WHERE Username = ? AND Password = ?";
        try (Connection connection = getConnection();
             PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, username);
            statement.setString(2, password);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            logger.error("Error validating user", e);
        }
        return false;
    }

    public static void main(String[] args) {
        boolean isValidUser = validateUser("admin", "password123");
        logger.info("Is valid user: " + isValidUser);
    }
}