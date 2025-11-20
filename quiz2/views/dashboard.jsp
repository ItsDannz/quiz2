<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - Task Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
    <style>
        .stat-card {
            border-radius: 12px;
            transition: transform 0.2s;
        }
        .stat-card:hover {
            transform: translateY(-5px);
        }
        .stat-icon {
            font-size: 2rem;
            opacity: 0.8;
        }
        .gradient-blue {
            background: linear-gradient(135deg, rgba(59, 130, 246, 0.1) 0%, rgba(59, 130, 246, 0.2) 100%);
            border-left: 4px solid #3b82f6;
        }
        .gradient-green {
            background: linear-gradient(135deg, rgba(34, 197, 94, 0.1) 0%, rgba(34, 197, 94, 0.2) 100%);
            border-left: 4px solid #22c55e;
        }
        .gradient-yellow {
            background: linear-gradient(135deg, rgba(234, 179, 8, 0.1) 0%, rgba(234, 179, 8, 0.2) 100%);
            border-left: 4px solid #eab308;
        }
        .gradient-purple {
            background: linear-gradient(135deg, rgba(168, 85, 247, 0.1) 0%, rgba(168, 85, 247, 0.2) 100%);
            border-left: 4px solid #a855f7;
        }
    </style>
</head>
<body>
    <jsp:include page="navbar.jsp" />
    
    <div class="container mt-4">
        <!-- Header -->
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h1 class="h2">Dashboard</h1>
                <p class="text-muted">Welcome! Here's your overview</p>
            </div>
            <div>
                <a href="lists" class="btn btn-primary me-2">
                    <i class="fas fa-list me-2"></i> View Lists
                </a>
                <a href="tasks" class="btn btn-primary">
                    <i class="fas fa-check-circle me-2"></i> View Tasks
                </a>
            </div>
        </div>
        
        <!-- Stats Cards -->
        <div class="row g-4 mb-4">
            <div class="col-md-3">
                <div class="card stat-card gradient-blue h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-start">
                            <div>
                                <p class="text-muted mb-1">Total Lists</p>
                                <h3 class="mb-0 text-primary">${stats.totalLists}</h3>
                            </div>
                            <i class="fas fa-list stat-icon text-primary"></i>
                        </div>
                        <p class="text-muted small mb-0 mt-2">Your task lists</p>
                    </div>
                </div>
            </div>
            
            <div class="col-md-3">
                <div class="card stat-card gradient-green h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-start">
                            <div>
                                <p class="text-muted mb-1">Total Tasks</p>
                                <h3 class="mb-0 text-success">${stats.totalTasks}</h3>
                            </div>
                            <i class="fas fa-check-circle stat-icon text-success"></i>
                        </div>
                        <p class="text-muted small mb-0 mt-2">All your tasks</p>
                    </div>
                </div>
            </div>
            
            <div class="col-md-3">
                <div class="card stat-card gradient-yellow h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-start">
                            <div>
                                <p class="text-muted mb-1">Pending Tasks</p>
                                <h3 class="mb-0 text-warning">${stats.pendingTasks}</h3>
                            </div>
                            <i class="fas fa-clock stat-icon text-warning"></i>
                        </div>
                        <p class="text-muted small mb-0 mt-2">Tasks to complete</p>
                    </div>
                </div>
            </div>
            
            <div class="col-md-3">
                <div class="card stat-card gradient-purple h-100 border-0 shadow-sm">
                    <div class="card-body">
                        <div class="d-flex justify-content-between align-items-start">
                            <div>
                                <p class="text-muted mb-1">Completed Tasks</p>
                                <h3 class="mb-0 text-purple">${stats.completedTasks}</h3>
                            </div>
                            <i class="fas fa-tasks stat-icon" style="color: #a855f7;"></i>
                        </div>
                        <p class="text-muted small mb-0 mt-2">Finished tasks</p>
                    </div>
                </div>
            </div>
        </div>
        
        <!-- Quick Actions & Recent Activity -->
        <div class="row g-4">
            <div class="col-md-6">
                <div class="card shadow-sm">
                    <div class="card-header bg-white">
                        <h5 class="card-title mb-0">Quick Actions</h5>
                    </div>
                    <div class="card-body">
                        <div class="d-grid gap-3">
                            <a href="lists" class="btn btn-outline-primary btn-lg text-start">
                                <i class="fas fa-list me-2"></i> View All Lists
                            </a>
                            <a href="tasks" class="btn btn-outline-primary btn-lg text-start">
                                <i class="fas fa-check-circle me-2"></i> View All Tasks
                            </a>
                        </div>
                    </div>
                </div>
            </div>
            
            <div class="col-md-6">
                <div class="card shadow-sm">
                    <div class="card-header bg-white">
                        <h5 class="card-title mb-0">Recent Activity</h5>
                    </div>
                    <div class="card-body">
                        <div class="d-flex align-items-start mb-3">
                            <div class="rounded-circle bg-primary bg-opacity-10 p-3 me-3">
                                <i class="fas fa-plus text-primary"></i>
                            </div>
                            <div>
                                <p class="mb-1 fw-medium">Welcome to Task Manager</p>
                                <p class="text-muted small mb-0">Get started by creating your first list or task</p>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>