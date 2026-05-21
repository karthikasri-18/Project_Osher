package com.osher.service;

import com.osher.dao.PaymentDAO;
import com.osher.dao.RegistrationDAO;
import com.osher.model.Event;
import com.osher.model.Payment;
import com.osher.model.Registration;
import com.osher.util.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

public class StudentService {
    
    private EventService eventService;
    private RegistrationDAO registrationDAO;
    private PaymentDAO paymentDAO;

    public StudentService() {
        this.eventService = new EventService();
        this.registrationDAO = new RegistrationDAO();
        this.paymentDAO = new PaymentDAO();
    }

    /**
     * transaction-managed enrollment process.
     * Enrollment + Payment Record creation.
     */
    public String enrollStudent(int userId, int eventId, String paymentRef) throws SQLException {
        Connection conn = null;
        
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // START TRANSACTION

            // 1. Check if event is valid
            Event event = eventService.getEventById(eventId);
            if (event == null) {
                return "Event not found or inactive.";
            }

            // 2. Check Overlap
            if (eventService.checkTimeOverlap(userId, event, conn)) {
                return "Time overlap with an existing registration.";
            }

            // 3. Check duplicate registration
            if (registrationDAO.isRegistered(eventId, userId, conn)) {
                return "Already registered for this event.";
            }

            // 4. Create Registration
            Registration reg = new Registration();
            reg.setEventId(eventId);
            reg.setUserId(userId);
            int registrationId = registrationDAO.createRegistration(reg, conn);
            
            if (registrationId == -1) {
                conn.rollback();
                return "Failed to create registration record.";
            }

            // 5. Create Payment record if fee > 0
            if (event.getFee().compareTo(BigDecimal.ZERO) > 0) {
                Payment payment = new Payment();
                payment.setRegistrationId(registrationId);
                payment.setPaymentReference(paymentRef);
                payment.setAmount(event.getFee());
                payment.setStatus("PENDING");
                
                if (!paymentDAO.createPayment(payment, conn)) {
                    conn.rollback();
                    return "Failed to record payment.";
                }
            } else {
                // Free event
                Payment payment = new Payment();
                payment.setRegistrationId(registrationId);
                payment.setPaymentReference("FREE");
                payment.setAmount(BigDecimal.ZERO);
                payment.setStatus("APPROVED");
                paymentDAO.createPayment(payment, conn);
            }

            conn.commit(); // COMMIT TRANSACTION
            return "SUCCESS";

        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e; // rethrow for controller logger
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
