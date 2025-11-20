<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - Task Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-5">
                <div class="card shadow-lg">
                    <div class="card-header bg-success text-white text-center">
                        <h4 class="mb-0">Register New Account</h4>
                    </div>
                    <div class="card-body">
                        
                        <% 
                            // Mendapatkan pesan error dari Servlet (jika ada kegagalan)
                            String errorMessage = (String) request.getAttribute("error");
                            String successMessage = (String) request.getAttribute("success");
                            
                            if (errorMessage != null) { 
                        %>
                            <div class="alert alert-danger" role="alert">
                                <%= errorMessage %>
                            </div>
                        <% 
                            } else if (successMessage != null) {
                        %>
                            <div class="alert alert-success" role="alert">
                                <%= successMessage %> <a href="login.jsp">Click To Login</a>.
                            </div>
                        <%
                            }
                        %>

                        <form action="register" method="POST">
                            
                            <div class="mb-3">
                                <label for="name" class="form-label">Name</label>
                                <input type="text" class="form-control" id="name" name="name" required>
                            </div>

                            <div class="mb-3">
                                <label for="email" class="form-label">Email</label>
                                <input type="email" class="form-control" id="email" name="email" required>
                            </div>
                            
                            <div class="mb-3">
                                <label for="password" class="form-label">Password</label>
                                <input type="password" class="form-control" id="password" name="password" required>
                            </div>
                            
                            <div class="d-grid gap-2">
                                <button type="submit" class="btn btn-success">Register</button>
                                <small class="text-center">
                                    Already Have Account? <a href="login.jsp">Login</a>
                                </small>
                            </div>
                        </form>
                        
                    </div>
                </div>
            </div>
        </div>
    </div>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>