<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Organizer Dashboard - Project Osher</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <header>
            <h1>Project Osher - Organizer Dashboard</h1>
            <nav>
                <a href="${pageContext.request.contextPath}/organizer/OrganizerDashboardServlet">Dashboard</a>
                <a href="#">Manage Events</a>
                <a href="#">Mark Attendance</a>
                <a href="${pageContext.request.contextPath}/LogoutServlet">Logout</a>
            </nav>
        </header>
        <div class="container fade-in">
            <div class="panel">
                <h2>Welcome, Department Organizer!</h2>
                <p>Select an option from the navigation menu above to manage events and participants.</p>
            </div>
        </div>
    </body>

    </html>