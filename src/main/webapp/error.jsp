<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Error - Project Osher</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    </head>

    <body>
        <header>
            <h1>Project Osher</h1>
        </header>
        <div class="container fade-in">
            <div class="panel login-container" style="text-align: center;">
                <h2 style="color: var(--error-color);">Something went wrong!</h2>
                <p class="error-msg">
                    <% String msg=(String) request.getAttribute("errorMessage"); if (msg==null) {
                        msg="An unexpected error occurred or you do not have permission to view this page." ; }
                        out.print(msg); %>
                </p>
                <br>
                <a href="${pageContext.request.contextPath}/login.jsp" class="btn">Return to Login</a>
            </div>
        </div>
    </body>

    </html>