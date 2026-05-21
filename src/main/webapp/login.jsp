<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <!DOCTYPE html>
    <html>

    <head>
        <meta charset="UTF-8">
        <title>Login - Project Osher</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
        <script src="${pageContext.request.contextPath}/js/script.js" defer></script>
    </head>

    <body>
        <header>
            <h1>Project Osher</h1>
        </header>
        <div class="container fade-in">
            <div class="panel login-container">
                <h2>Welcome Back</h2>

                <% if(request.getAttribute("errorMessage") !=null) { %>
                    <div class="error-msg">
                        <%= request.getAttribute("errorMessage") %>
                    </div>
                    <% } %>
                        <% if(request.getAttribute("successMessage") !=null) { %>
                            <div class="success-msg">
                                <%= request.getAttribute("successMessage") %>
                            </div>
                            <% } %>

                                <form action="${pageContext.request.contextPath}/AuthServlet" method="POST"
                                    class="validate-form">
                                    <!-- Action hidden field to specify login -->
                                    <input type="hidden" name="action" value="login">

                                    <div class="form-group">
                                        <label for="email">Email</label>
                                        <input type="email" id="email" name="email" required
                                            placeholder="Enter your email">
                                    </div>

                                    <div class="form-group">
                                        <label for="password">Password</label>
                                        <input type="password" id="password" name="password" required
                                            placeholder="Enter your password">
                                    </div>

                                    <button type="submit" class="btn" style="width: 100%;">Login</button>
                                </form>
            </div>
        </div>
    </body>

    </html>