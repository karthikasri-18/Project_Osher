package com.osher.dao;

import com.osher.model.Registration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class RegistrationDAO {
    
    // Requires Connection injection for complex transaction management
    public int createRegistration(Registration reg, Connection conn) throws SQLException {
        String sql = "INSERT INTO registrations (event_id, user_id) VALUES (?, ?)";
        // Return generated key
        try (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, reg.getEventId());
            stmt.setInt(2, reg.getUserId());
            stmt.executeUpdate();
            
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1); // Return Registration ID
                }
            }
        }
        return -1;
    }
    
    // Simple check if user is already registered for an event
    public boolean isRegistered(int eventId, int userId, Connection conn) throws SQLException {
        String sql = "SELECT 1 FROM registrations WHERE event_id = ? AND user_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            stmt.setInt(2, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next();
            }
        }
    }
}
