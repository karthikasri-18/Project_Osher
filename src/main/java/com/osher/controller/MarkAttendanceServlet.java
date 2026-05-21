package com.osher.controller;

import com.osher.service.OrganizerService;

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

@WebServlet("/organizer/MarkAttendanceServlet")
public class MarkAttendanceServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(MarkAttendanceServlet.class.getName());
    private OrganizerService organizerService;

    @Override
    public void init() {
        this.organizerService = new OrganizerService();
    }

    // CSRF/Method Enforcement: Modifications must be POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String regIdStr = request.getParameter("registrationId");
        String status = request.getParameter("status"); // PRESENT / ABSENT
        String isWinnerStr = request.getParameter("isWinner"); // true / false

        if (regIdStr == null || status == null || (!"PRESENT".equals(status) && !"ABSENT".equals(status))) {
            request.setAttribute("errorMessage", "Invalid attendance parameters.");
            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);
            return;
        }

        try {
            int registrationId = Integer.parseInt(regIdStr);
            boolean isWinner = Boolean.parseBoolean(isWinnerStr);

            // Call Service to process attendance + certificate inside a DB transaction
            String result = organizerService.markAttendanceAndCertificate(registrationId, status, isWinner);

            if ("SUCCESS".equals(result)) {
                LOGGER.log(Level.INFO, "Attendance marked and certificate logic applied for registration {0}", registrationId);
                request.setAttribute("successMessage", "Attendance successfully marked and certificates processed.");
            } else {
                LOGGER.log(Level.WARNING, "Failed to mark attendance for reg {0}: {1}", new Object[]{registrationId, result});
                request.setAttribute("errorMessage", result);
            }

            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid Registration ID.");
            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);
        } catch (SQLIntegrityConstraintViolationException e) {
            LOGGER.log(Level.WARNING, "Duplicate attendance mark attempted for reg {0}", regIdStr);
            request.setAttribute("errorMessage", "Attendance has already been recorded for this student.");
            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error during marking attendance", e);
            request.setAttribute("errorMessage", "A system error occurred. Please try again later.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LOGGER.log(Level.WARNING, "Attempted GET request to MarkAttendanceServlet");
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET not supported for marking attendance.");
    }
}
