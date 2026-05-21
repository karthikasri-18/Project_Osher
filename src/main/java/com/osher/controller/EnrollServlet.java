package com.osher.controller;

import com.osher.service.StudentService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/student/EnrollServlet")
public class EnrollServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(EnrollServlet.class.getName());
    private StudentService studentService;

    @Override
    public void init() {
        this.studentService = new StudentService();
    }

    // CSRF/Method Enforcement: Modifications must be POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String eventIdParam = request.getParameter("eventId");
        String paymentRef = request.getParameter("paymentRef"); // Simulated payment reference from form

        if (eventIdParam == null || eventIdParam.trim().isEmpty() || paymentRef == null || paymentRef.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Event ID and Payment Reference are required.");
            request.getRequestDispatcher("/student/StudentDashboardServlet").forward(request, response);
            return;
        }

        try {
            int eventId = Integer.parseInt(eventIdParam);
            int userId = (Integer) request.getSession().getAttribute("userId"); // Guaranteed by AuthFilter

            // Call Transactional Service Logic
            String result = studentService.enrollStudent(userId, eventId, paymentRef);

            if ("SUCCESS".equals(result)) {
                LOGGER.log(Level.INFO, "User {0} successfully enrolled in event {1}", new Object[]{userId, eventId});
                request.setAttribute("successMessage", "Successfully enrolled and payment submitted for approval.");
            } else {
                LOGGER.log(Level.WARNING, "Enrollment failed for User {0} in event {1}: {2}", new Object[]{userId, eventId, result});
                request.setAttribute("errorMessage", result);
            }
            
            // Re-route to Dashboard (which handles data loading)
            request.getRequestDispatcher("/student/StudentDashboardServlet").forward(request, response);

        } catch (NumberFormatException e) {
            LOGGER.log(Level.WARNING, "Invalid Event ID format: {0}", eventIdParam);
            request.setAttribute("errorMessage", "Invalid Event Data.");
            request.getRequestDispatcher("/student/StudentDashboardServlet").forward(request, response);
        } catch (SQLIntegrityConstraintViolationException e) {
            LOGGER.log(Level.WARNING, "Concurrency collision or duplicate enrollment for user {0} and event {1}", new Object[]{request.getSession().getAttribute("userId"), eventIdParam});
            request.setAttribute("errorMessage", "You are already registered for this event.");
            request.getRequestDispatcher("/student/StudentDashboardServlet").forward(request, response);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error during enrollment", e);
            request.setAttribute("errorMessage", "A system error occurred. Please try again later.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LOGGER.log(Level.WARNING, "Attempted GET request to EnrollServlet");
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET not supported for enrollment. Please submit via the form.");
    }
}
