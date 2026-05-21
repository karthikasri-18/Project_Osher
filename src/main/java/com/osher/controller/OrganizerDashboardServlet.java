package com.osher.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/organizer/OrganizerDashboardServlet")
public class OrganizerDashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Enforce MVC pattern: preload data here before forwarding
        request.getRequestDispatcher("/organizer/dashboard.jsp").forward(request, response);
    }
}
