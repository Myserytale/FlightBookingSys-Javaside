// UserRepository.java
package org.example.repositories;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.example.models.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.example.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;


public class UserRepository {
    private static final Logger logger = LogManager.getLogger(UserRepository.class);

    public void save(User user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(user);
            transaction.commit();
            logger.info("User saved: {}", user.getUsername());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error saving user", e);
        }
    }

    public List<User> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from User", User.class).list();
        } catch (Exception e) {
            logger.error("Error fetching all users", e);
            return List.of();
        }
    }

    public User findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(User.class, id);
        } catch (Exception e) {
            logger.error("Error fetching user by ID", e);
            return null;
        }
    }

    public void update(User user) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(user);
            transaction.commit();
            logger.info("User updated: {}", user.getUsername());
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error updating user", e);
        }
    }

    public void delete(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            User user = session.get(User.class, id);
            if (user != null) {
                session.delete(user);
                logger.info("User deleted: {}", user.getUsername());
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            logger.error("Error deleting user", e);
        }
    }
}



//public class UserRepository {
//    private static final Logger logger = LogManager.getLogger(UserRepository.class);
//    private static final String CONNECTION_STRING = "jdbc:sqlite:C:/Users/vboxuser/source/repos/mpp-cs-ubbcluj/project-c-Myserytale/FlightAgency/bin/Debug/net9.0-windows/travel_agency.db";
//
//    private Connection getConnection() throws SQLException {
//        return DriverManager.getConnection(CONNECTION_STRING);
//    }
//
//    public User getUserById(int id) throws SQLException {
//        logger.info("Getting user by ID: {}", id);
//        String query = "SELECT * FROM Users WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setInt(1, id);
//            try (ResultSet resultSet = statement.executeQuery()) {
//                if (resultSet.next()) {
//                    logger.info("User found: {}", resultSet.getString("username"));
//                    return new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("password"));
//                }
//            }
//        }
//        logger.warn("User not found with ID: {}", id);
//        return null;
//    }
//
//    public User getUserByUsername(String username) throws SQLException {
//        logger.info("Getting user by username: {}", username);
//        String query = "SELECT * FROM Users WHERE username = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, username);
//            try (ResultSet resultSet = statement.executeQuery()) {
//                if (resultSet.next()) {
//                    logger.info("User found: {}", resultSet.getString("username"));
//                    return new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("password"));
//                }
//            }
//        }
//        logger.warn("User not found with username: {}", username);
//        return null;
//    }
//
//    public List<User> getAllUsers() throws SQLException {
//        logger.info("Getting all users");
//        List<User> users = new ArrayList<>();
//        String query = "SELECT * FROM Users";
//        try (Connection connection = getConnection();
//             Statement statement = connection.createStatement();
//             ResultSet resultSet = statement.executeQuery(query)) {
//            while (resultSet.next()) {
//                users.add(new User(resultSet.getInt("id"), resultSet.getString("username"), resultSet.getString("password")));
//            }
//        }
//        logger.info("Total users found: {}", users.size());
//        return users;
//    }
//
//    public void addUser(User user) throws SQLException {
//        logger.info("Adding user: {}", user.getUsername());
//        String query = "INSERT INTO Users (username, password) VALUES (?, ?)";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, user.getUsername());
//            statement.setString(2, user.getPassword());
//            statement.executeUpdate();
//        }
//        logger.info("User added: {}", user.getUsername());
//    }
//
//    public void updateUser(User user) throws SQLException {
//        logger.info("Updating user: {}", user.getUsername());
//        String query = "UPDATE Users SET username = ?, password = ? WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setString(1, user.getUsername());
//            statement.setString(2, user.getPassword());
//            statement.setInt(3, user.getId());
//            statement.executeUpdate();
//        }
//        logger.info("User updated: {}", user.getUsername());
//    }
//
//    public void deleteUser(int id) throws SQLException {
//        logger.info("Deleting user with ID: {}", id);
//        String query = "DELETE FROM Users WHERE id = ?";
//        try (Connection connection = getConnection();
//             PreparedStatement statement = connection.prepareStatement(query)) {
//            statement.setInt(1, id);
//            statement.executeUpdate();
//        }
//        logger.info("User deleted with ID: {}", id);
//    }
//}