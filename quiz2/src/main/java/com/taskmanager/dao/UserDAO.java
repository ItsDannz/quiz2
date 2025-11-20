package com.taskmanager.dao;

import com.taskmanager.model.User;
import com.taskmanager.util.DatabaseConnection; 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    private static final String VALIDATE_USER_SQL = 
        "SELECT id, name, email, password FROM users WHERE email = ?"; 
    
    private static final String INSERT_USER_SQL = 
        "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
    
    private static final String CHECK_EMAIL_SQL = 
        "SELECT id FROM users WHERE email = ?";

    public User validateUser(String email, String password) throws SQLException {
        User user = null;

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(VALIDATE_USER_SQL)) {
            
            preparedStatement.setString(1, email);
            
            try (ResultSet rs = preparedStatement.executeQuery()) {
                if (rs.next()) {
                    String hashedPassword = rs.getString("password");

                    if (password.equals(hashedPassword)) { 
                    
                        user = new User();
                        user.setId(rs.getInt("id"));
                        user.setName(rs.getString("name"));
                        user.setEmail(rs.getString("email"));
                    }
                }
            }
        } 
        return user;
    }
    
    public boolean isEmailRegistered(String email) throws SQLException {
        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(CHECK_EMAIL_SQL)) {
            preparedStatement.setString(1, email);
            try (ResultSet rs = preparedStatement.executeQuery()) {
                return rs.next(); 
            }
        }
    }

    public void registerUser(User user) throws SQLException {
        
        String hashedPassword = user.getPassword();

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(INSERT_USER_SQL)) {
            
            preparedStatement.setString(1, user.getName());
            preparedStatement.setString(2, user.getEmail());
            preparedStatement.setString(3, hashedPassword); 
            
            preparedStatement.executeUpdate();
        }
    }
}