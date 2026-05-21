package com.osher.service;

import com.osher.dao.AttendanceDAO;
import com.osher.dao.EventDAO;
import com.osher.dao.PaymentDAO;
import com.osher.model.Attendance;
import com.osher.model.Event;
import com.osher.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class OrganizerService {
    
    private EventDAO eventDAO;
    private PaymentDAO paymentDAO;
    private AttendanceDAO attendanceDAO;
    private CertificateService certService;

    public OrganizerService() {
        this.eventDAO = new EventDAO();
        this.paymentDAO = new PaymentDAO();
        this.attendanceDAO = new AttendanceDAO();
        this.certService = new CertificateService();
    }

    public boolean createEvent(Event event) throws SQLException {
        return eventDAO.createEvent(event);
    }

    public boolean approvePayment(int paymentId) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return paymentDAO.updatePaymentStatus(paymentId, "APPROVED", conn);
        }
    }

    public boolean rejectPayment(int paymentId) throws SQLException {
        try (Connection conn = DBConnection.getConnection()) {
            return paymentDAO.updatePaymentStatus(paymentId, "REJECTED", conn);
        }
    }

    /**
     * Mark attendance + trigger certificate generation transaction
     */
    public String markAttendanceAndCertificate(int registrationId, String status, boolean isWinner) throws SQLException {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // START TRANSACTION
            
            // 1. Double mark check (optional logic, skip for now. Database will throw error if PK duplicate or custom check)
            if (attendanceDAO.getAttendanceByRegistration(registrationId, conn)) {
                return "Attendance already marked.";
            }

            // 2. Mark Attendance
            Attendance att = new Attendance();
            att.setRegistrationId(registrationId);
            att.setStatus(status);
            att.setWinner(isWinner);
            
            if (!attendanceDAO.markAttendance(att, conn)) {
                conn.rollback();
                return "Failed to mark attendance";
            }

            // 3. Process Certificate Generation
            if (!certService.processCertificate(registrationId, status, isWinner, conn)) {
                conn.rollback();
                return "Failed to process certificate rules";
            }

            conn.commit();
            return "SUCCESS";

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
