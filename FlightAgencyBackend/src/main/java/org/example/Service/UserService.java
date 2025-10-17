package org.example.Service;

import org.example.models.User;
import org.example.repositories.UserRepository;

import java.sql.SQLException;
import java.util.List;

public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAllUsers() throws SQLException {
        return userRepository.findAll(); // Corrected method name
    }

    public void addUser(User user) throws SQLException {
        userRepository.save(user); // Corrected method name
    }

    public void updateUser(User user) throws SQLException {
        userRepository.update(user); // Corrected method name
    }

    public void deleteUser(int id) throws SQLException {
        userRepository.delete(id); // Corrected method name
    }
}