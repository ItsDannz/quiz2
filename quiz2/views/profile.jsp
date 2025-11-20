<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.taskmanager.model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Profile</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card shadow-sm">
                    <div class="card-header bg-info text-white">
                        <h4 class="mb-0">User Profile</h4>
                    </div>
                    <div class="card-body">
                        
                        <% 
                            // Mengambil objek User dari session
                            User user = (User) session.getAttribute("user");
                            
                            // Cek jika objek User ada (meskipun sudah dicek di Servlet)
                            if (user != null) {
                        %>
                                <table class="table table-bordered">
                                    <tr>
                                        <th style="width: 30%;">User ID</th>
                                        <td><%= user.getId() %></td>
                                    </tr>
                                    <tr>
                                        <th>Name</th>
                                        <td><%= user.getName() %></td>
                                    </tr>
                                    <tr>
                                        <th>Email</th>
                                        <td><%= user.getEmail() %></td>
                                    </tr>
                                </table>
                                
                                <a href="dashboard" class="btn btn-primary">Back To Dashboard</a>
                                
                        <% } else { %>
                                <div class="alert alert-warning">
                                    You are not logged in, please log in <a href="login.jsp">Login</a>.
                                </div>
                        <% } %>
                        
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>