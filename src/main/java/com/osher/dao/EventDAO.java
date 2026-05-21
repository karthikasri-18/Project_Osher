package com.osher.dao;

import com.osher.model.Event;
import com.osher.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EventDAO {

    public List<Event> getAllActiveEvents() throws SQLException {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT * FROM events WHERE status = 'ACTIVE' ORDER BY event_date ASC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                events.add(mapResultSetToEvent(rs));
            }
        }
        return events;
    }
    
    public Event getEventById(int eventId) throws SQLException {
        Event event = null;
        String sql = "SELECT * FROM events WHERE event_id = ? AND status = 'ACTIVE'";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, eventId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    event = mapResultSetToEvent(rs);
                }
            }
        }
        return event;
    }

    // Notice we pass the Connection in for Transaction control context if needed
    public List<Event> getEventsByUserRegistration(int userId, Connection conn) throws SQLException {
        List<Event> events = new ArrayList<>();
        String sql = "SELECT e.* FROM events e " +
                     "JOIN registrations r ON e.event_id = r.event_id " +
                     "WHERE r.user_id = ? AND e.status = 'ACTIVE'";
                     
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, userId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    events.add(mapResultSetToEvent(rs));
                }
            }
        }
        return events;
    }

    public boolean createEvent(Event event) throws SQLException {
        String sql = "INSERT INTO events (department_id, title, description, event_date, start_time, end_time, fee) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, event.getDepartmentId());
            stmt.setString(2, event.getTitle());
            stmt.setString(3, event.getDescription());
            stmt.setDate(4, event.getEventDate());
            stmt.setTime(5, event.getStartTime());
            stmt.setTime(6, event.getEndTime());
            stmt.setBigDecimal(7, event.getFee());
            return stmt.executeUpdate() > 0;
        }
    }

    private Event mapResultSetToEvent(ResultSet rs) throws SQLException {
        Event event = new Event();
        event.setEventId(rs.getInt("event_id"));
        event.setDepartmentId(rs.getInt("department_id"));
        event.setTitle(rs.getString("title"));
        event.setDescription(rs.getString("description"));
        event.setEventDate(rs.getDate("event_date"));
        event.setStartTime(rs.getTime("start_time"));
        event.setEndTime(rs.getTime("end_time"));
        event.setFee(rs.getBigDecimal("fee"));
        event.setStatus(rs.getString("status"));
        event.setCreatedAt(rs.getTimestamp("created_at"));
        return event;
    }
}
