package com.osher.filter;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

@WebFilter("/*")
public class AuthFilter implements Filter {

    private static final Logger LOGGER = Logger.getLogger(AuthFilter.class.getName());

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse res = (HttpServletResponse) response;
        HttpSession session = req.getSession(false);

        String uri = req.getRequestURI();
        
        // Allowed paths (public exclusions)
        boolean isPublic = uri.endsWith("login.jsp") || 
                           uri.endsWith("error.jsp") || 
                           uri.contains("/AuthServlet") || 
                           uri.contains("/LogoutServlet") || 
                           uri.contains("/css/") || 
                           uri.contains("/js/");

        if (isPublic) {
            chain.doFilter(request, response);
            return;
        }

        // If not public, must have session and role
        if (session == null || session.getAttribute("role") == null) {
            LOGGER.log(Level.WARNING, "Blocked access to {0}. No active session.", uri);
            res.sendRedirect(req.getContextPath() + "/login.jsp?errorMessage=Session Expired. Please login.");
            return;
        }

        String role = (String) session.getAttribute("role");
        
        // Strict Path Role checking
        if (uri.contains("/admin/") && !"ADMIN".equals(role)) {
            LOGGER.log(Level.WARNING, "Role mismatch: User {0} with role {1} attempted admin access.", new Object[]{session.getAttribute("userId"), role});
            req.setAttribute("errorMessage", "Access Denied: You require Administrator privileges.");
            req.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        if (uri.contains("/organizer/") && !"DEPARTMENT".equals(role)) {
            LOGGER.log(Level.WARNING, "Role mismatch: User {0} with role {1} attempted organizer access.", new Object[]{session.getAttribute("userId"), role});
            req.setAttribute("errorMessage", "Access Denied: You require Organizer privileges.");
            req.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        if (uri.contains("/student/") && !"STUDENT".equals(role)) {
            LOGGER.log(Level.WARNING, "Role mismatch: User {0} with role {1} attempted student access.", new Object[]{session.getAttribute("userId"), role});
            req.setAttribute("errorMessage", "Access Denied: You require Student privileges.");
            req.getRequestDispatcher("/error.jsp").forward(request, response);
            return;
        }

        // Allowed
        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
