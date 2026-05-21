package com.osher.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/admin/AdminDashboardServlet")
public class AdminDashboardServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Enforce MVC pattern: direct JSP access is blocked, data would be loaded here.
        // For Phase 1, just forward to the JSP.
        request.getRequestDispatcher("/admin/dashboard.jsp").forward(request, response);
    }
}
