<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Admin Dashboard - Project Osher</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <header>
            <h1>Project Osher - Admin Dashboard</h1>
            <nav>
                <a href="${pageContext.request.contextPath}/admin/AdminDashboardServlet">Dashboard</a>
                <a href="#">Manage Users</a>
                <a href="${pageContext.request.contextPath}/LogoutServlet">Logout</a>
            </nav>
        </header>
        <div class="container fade-in">
            <div class="panel">
                <h2>Welcome, Admin!</h2>
                <p>Select an option from the navigation menu above to manage the system.</p>
            </div>
        </div>
    </body>

    </html>