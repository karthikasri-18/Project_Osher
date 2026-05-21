package com.osher.controller;

import com.osher.model.Event;
import com.osher.service.OrganizerService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.SQLException;
import java.sql.Time;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/organizer/CreateEventServlet")
public class CreateEventServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(CreateEventServlet.class.getName());
    private OrganizerService organizerService;

    @Override
    public void init() {
        this.organizerService = new OrganizerService();
    }

    // CSRF/Method Enforcement: Modifications must be POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String eventDateStr = request.getParameter("eventDate");
        String startTimeStr = request.getParameter("startTime");
        String endTimeStr = request.getParameter("endTime");
        String feeStr = request.getParameter("fee");
        
        // Basic Server Side Validation
        if (title == null || title.trim().isEmpty() || eventDateStr == null || eventDateStr.trim().isEmpty() || 
            startTimeStr == null || startTimeStr.trim().isEmpty() || endTimeStr == null || endTimeStr.trim().isEmpty() ||
            feeStr == null || feeStr.trim().isEmpty()) {
            
            request.setAttribute("errorMessage", "All required fields must be filled out.");
            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);
            return;
        }

        try {
            int departmentId = (Integer) request.getSession().getAttribute("userId"); // Guaranteed by AuthFilter mapped 1-to-1

            Event event = new Event();
            event.setDepartmentId(departmentId);
            event.setTitle(title.trim());
            event.setDescription(description != null ? description.trim() : "");
            event.setEventDate(Date.valueOf(eventDateStr)); // Format: yyyy-mm-dd
            
            // Format: hh:mm
            Time tStart = Time.valueOf(startTimeStr + ":00");
            Time tEnd = Time.valueOf(endTimeStr + ":00");

            if (tStart.compareTo(tEnd) >= 0) {
                request.setAttribute("errorMessage", "Start time must be before end time.");
                request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);
                return;
            }

            event.setStartTime(tStart);
            event.setEndTime(tEnd);
            
            event.setFee(new BigDecimal(feeStr));

            if (organizerService.createEvent(event)) {
                LOGGER.log(Level.INFO, "Department {0} created event: {1}", new Object[]{departmentId, title});
                request.setAttribute("successMessage", "Event successfully created.");
            } else {
                request.setAttribute("errorMessage", "Failed to create event. Please try again.");
            }
            
            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);

        } catch (IllegalArgumentException e) { // Catches NumberFormat, Date/Time parsing errors
            LOGGER.log(Level.WARNING, "Invalid input format while creating event.", e);
            request.setAttribute("errorMessage", "Invalid format for Date, Time, or Fee.");
            request.getRequestDispatcher("/organizer/OrganizerDashboardServlet").forward(request, response);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error during event creation", e);
            request.setAttribute("errorMessage", "A system error occurred. Please try again later.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        LOGGER.log(Level.WARNING, "Attempted GET request to CreateEventServlet");
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET not supported for creating events.");
    }
}
