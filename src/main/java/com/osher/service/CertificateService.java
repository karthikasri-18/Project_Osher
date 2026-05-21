package com.osher.service;

import com.osher.dao.CertificateDAO;
import com.osher.model.Certificate;

import java.sql.Connection;
import java.sql.SQLException;

public class CertificateService {

    private CertificateDAO certDAO;

    public CertificateService() {
        this.certDAO = new CertificateDAO();
    }

    /**
     * Business rules:
     * - Present + Winner = HARDCOPY
     * - Present + Not Winner = E_CERT
     * - Absent = NONE
     */
    public boolean processCertificate(int registrationId, String attendanceStatus, boolean isWinner, Connection conn) throws SQLException {
        String typeStr = "NONE";
        
        if ("PRESENT".equalsIgnoreCase(attendanceStatus)) {
            if (isWinner) {
                typeStr = "HARDCOPY";
            } else {
                typeStr = "E_CERT";
            }
        }

        Certificate cert = new Certificate();
        cert.setRegistrationId(registrationId);
        cert.setCertificateType(typeStr);

        return certDAO.createCertificate(cert, conn);
    }
}
