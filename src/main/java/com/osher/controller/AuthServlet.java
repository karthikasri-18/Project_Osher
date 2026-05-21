package com.osher.controller;

import com.osher.model.User;
import com.osher.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebServlet("/AuthServlet")
public class AuthServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(AuthServlet.class.getName());
    private AuthService authService;

    @Override
    public void init() {
        this.authService = new AuthService();
    }

    // Login is a state-changing operation, must be POST
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (!"login".equals(action)) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid Action");
            return;
        }

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Email and Password cannot be empty.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        try {
            User user = authService.login(email.trim(), password);
            if (user != null) {
                HttpSession session = request.getSession(true);
                session.setMaxInactiveInterval(1800); // 30 mins timeout
                session.setAttribute("userId", user.getUserId());
                session.setAttribute("name", user.getName());
                session.setAttribute("role", user.getRole());
                
                LOGGER.log(Level.INFO, "User {0} logged in successfully.", user.getEmail());

                if ("ADMIN".equals(user.getRole())) {
                    response.sendRedirect(request.getContextPath() + "/admin/AdminDashboardServlet");
                } else if ("DEPARTMENT".equals(user.getRole())) {
                    response.sendRedirect(request.getContextPath() + "/organizer/OrganizerDashboardServlet");
                } else if ("STUDENT".equals(user.getRole())) {
                    response.sendRedirect(request.getContextPath() + "/student/StudentDashboardServlet");
                }
            } else {
                LOGGER.log(Level.WARNING, "Failed login attempt for email {0}.", email);
                request.setAttribute("errorMessage", "Invalid email or password.");
                request.getRequestDispatcher("/login.jsp").forward(request, response);
            }

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database error during login", e);
            request.setAttribute("errorMessage", "A system error occurred. Please try again later.");
            request.getRequestDispatcher("/error.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Enforce method: Do not process logins over GET
        LOGGER.log(Level.WARNING, "Attempted GET request to AuthServlet");
        response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "GET not supported for login");
    }
}