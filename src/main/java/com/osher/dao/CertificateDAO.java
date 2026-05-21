package com.osher.dao;

import com.osher.model.Certificate;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CertificateDAO {

    public boolean createCertificate(Certificate certificate, Connection conn) throws SQLException {
        String sql = "INSERT INTO certificates (registration_id, certificate_type) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, certificate.getRegistrationId());
            stmt.setString(2, certificate.getCertificateType());
            return stmt.executeUpdate() > 0;
        }
    }
}
