package com.osher.dao;

import com.osher.model.Attendance;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AttendanceDAO {

    public boolean markAttendance(Attendance attendance, Connection conn) throws SQLException {
        // Upsert behavior might be needed, but we stick to pure insert or update depending on logic.
        // Assuming simple INSERT for marking attendance.
        String sql = "INSERT INTO attendance (registration_id, status, is_winner) VALUES (?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, attendance.getRegistrationId());
            stmt.setString(2, attendance.getStatus());
            stmt.setBoolean(3, attendance.isWinner());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean getAttendanceByRegistration(int registrationId, Connection conn) throws SQLException {
        String sql = "SELECT 1 FROM attendance WHERE registration_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, registrationId);
            try(ResultSet rs = stmt.executeQuery()){
                return rs.next();
            }
        }
    }
}
