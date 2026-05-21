package com.osher.dao;

import com.osher.model.Payment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PaymentDAO {

    public boolean createPayment(Payment payment, Connection conn) throws SQLException {
        String sql = "INSERT INTO payments (registration_id, payment_reference, amount, status) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, payment.getRegistrationId());
            stmt.setString(2, payment.getPaymentReference());
            stmt.setBigDecimal(3, payment.getAmount());
            stmt.setString(4, payment.getStatus());
            return stmt.executeUpdate() > 0;
        }
    }

    public boolean updatePaymentStatus(int paymentId, String status, Connection conn) throws SQLException {
        String sql = "UPDATE payments SET status = ? WHERE payment_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, paymentId);
            return stmt.executeUpdate() > 0;
        }
    }

    public Payment getPaymentByRegistrationId(int registrationId, Connection conn) throws SQLException {
        String sql = "SELECT * FROM payments WHERE registration_id = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, registrationId);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    Payment p = new Payment();
                    p.setPaymentId(rs.getInt("payment_id"));
                    p.setRegistrationId(rs.getInt("registration_id"));
                    p.setPaymentReference(rs.getString("payment_reference"));
                    p.setAmount(rs.getBigDecimal("amount"));
                    p.setStatus(rs.getString("status"));
                    p.setSubmittedAt(rs.getTimestamp("submitted_at"));
                    return p;
                }
            }
        }
        return null;
    }
}
