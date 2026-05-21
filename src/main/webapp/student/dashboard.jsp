<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Student Dashboard - Project Osher</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <header>
            <h1>Project Osher - Student Dashboard</h1>
            <nav>
                <a href="${pageContext.request.contextPath}/student/StudentDashboardServlet">Dashboard</a>
                <a href="#">Browse Events</a>
                <a href="#">My Enrollments & Certificates</a>
                <a href="${pageContext.request.contextPath}/LogoutServlet">Logout</a>
            </nav>
        </header>
        <div class="container fade-in">
            <div class="panel">
                <h2>Welcome, Student!</h2>
                <p>Explore incoming events or check your past certificates from the menu above.</p>
            </div>
        </div>
    </body>

    </html>