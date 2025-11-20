<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Tasks - Task Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="navbar.jsp" />
    
    <div class="container mt-4">
        <!-- Toast Notifications -->
        <c:if test="${not empty sessionScope.success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                <i class="fas fa-check-circle"></i> ${sessionScope.success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:remove var="success" scope="session" />
        </c:if>
        
        <c:if test="${not empty sessionScope.error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                <i class="fas fa-exclamation-circle"></i> ${sessionScope.error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
            <c:remove var="error" scope="session" />
        </c:if>
        
        <!-- Header -->
        <div class="d-flex justify-content-between align-items-center mb-4">
            <div>
                <h1 class="h2">Tasks</h1>
                <p class="text-muted">Manage your tasks and stay organized</p>
            </div>
            <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#taskModal">
                <i class="fas fa-plus me-2"></i> New Task
            </button>
        </div>
        
        <!-- Search and Filter -->
        <div class="row mb-4">
            <div class="col-md-8">
                <form action="tasks" method="get" class="d-flex">
                    <input type="text" class="form-control me-2" name="search" 
                           placeholder="Search tasks..." value="${search}">
                    <input type="hidden" name="filter" value="${filter}">
                    <button type="submit" class="btn btn-outline-primary">
                        <i class="fas fa-search"></i>
                    </button>
                </form>
            </div>
            <div class="col-md-4">
                <select class="form-select" onchange="filterTasks(this.value)">
                    <option value="all" ${filter == 'all' ? 'selected' : ''}>All Tasks</option>
                    <option value="completed" ${filter == 'completed' ? 'selected' : ''}>Completed</option>
                    <option value="pending" ${filter == 'pending' ? 'selected' : ''}>Pending</option>
                </select>
            </div>
        </div>
        
        <!-- Tasks Table -->
        <div class="card shadow-sm">
            <div class="card-body p-0">
                <div class="table-responsive">
                    <table class="table table-hover mb-0">
                        <thead class="table-light">
                            <tr>
                                <th>Title</th>
                                <th>Description</th>
                                <th>List</th>
                                <th>Due Date</th>
                                <th>Status</th>
                                <th class="text-end">Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="task" items="${tasks}">
                                <tr>
                                    <td class="fw-medium">${task.title}</td>
                                    <td class="text-truncate" style="max-width: 200px;">
                                        ${not empty task.description ? task.description : 'No description'}
                                    </td>
                                    <td>
                                        <i class="fas fa-list me-1"></i> ${task.listTitle}
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty task.dueDate}">
                                                <i class="fas fa-calendar me-1"></i>
                                                <fmt:formatDate value="${task.dueDate}" pattern="MMM dd, yyyy"/>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="text-muted">No due date</span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${task.completed}">
                                                <span class="badge bg-success">
                                                    <i class="fas fa-check-circle"></i> Completed
                                                </span>
                                            </c:when>
                                            <c:otherwise>
                                                <span class="badge bg-warning">
                                                    <i class="fas fa-clock"></i> Pending
                                                </span>
                                            </c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td class="text-end">
                                        <button class="btn btn-sm btn-outline-primary me-1" 
                                                onclick="editTask(${task.id}, '${task.title}', 
                                                '${task.description}', ${task.listId}, 
                                                '${task.dueDate}', ${task.completed})">
                                            <i class="fas fa-edit"></i>
                                        </button>
                                        <form action="tasks" method="post" style="display:inline;">
                                            <input type="hidden" name="action" value="delete">
                                            <input type="hidden" name="id" value="${task.id}">
                                            <button type="submit" class="btn btn-sm btn-outline-danger" 
                                                    onclick="return confirm('Are you sure?')">
                                                <i class="fas fa-trash"></i>
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>
                            
                            <c:if test="${empty tasks}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted py-4">
                                        <i class="fas fa-inbox fa-2x mb-2"></i>
                                        <p>No tasks found</p>
                                    </td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Task Modal -->
    <div class="modal fade" id="taskModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <form action="tasks" method="post" id="taskForm">
                    <div class="modal-header">
                        <h5 class="modal-title" id="modalTitle">Create New Task</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <input type="hidden" name="action" id="formAction" value="create">
                        <input type="hidden" name="id" id="taskId">
                        
                        <div class="mb-3">
                            <label for="title" class="form-label">Title</label>
                            <input type="text" class="form-control" id="title" name="title" required>
                        </div>
                        
                        <div class="mb-3">
                            <label for="description" class="form-label">Description</label>
                            <textarea class="form-control" id="description" name="description" rows="3"></textarea>
                        </div>
                        
                        <div class="mb-3">
                            <label for="list_id" class="form-label">List</label>
                            <select class="form-select" id="list_id" name="list_id" required>
                                <option value="">Select a list</option>
                                <c:forEach var="list" items="${lists}">
                                    <option value="${list.id}">${list.title}</option>
                                </c:forEach>
                            </select>
                        </div>
                        
                        <div class="mb-3">
                            <label for="due_date" class="form-label">Due Date</label>
                            <input type="date" class="form-control" id="due_date" name="due_date">
                        </div>
                        
                        <div class="form-check">
                            <input class="form-check-input" type="checkbox" id="is_completed" name="is_completed">
                            <label class="form-check-label" for="is_completed">
                                Completed
                            </label>
                        </div>
                    </div>
                    <div class="modal-footer">
                        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancel</button>
                        <button type="submit" class="btn btn-primary" id="submitBtn">Create</button>
                    </div>
                </form>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script>
        function editTask(id, title, description, listId, dueDate, isCompleted) {
            document.getElementById('modalTitle').textContent = 'Edit Task';
            document.getElementById('formAction').value = 'update';
            document.getElementById('taskId').value = id;
            document.getElementById('title').value = title;
            document.getElementById('description').value = description || '';
            document.getElementById('list_id').value = listId;
            document.getElementById('due_date').value = dueDate || '';
            document.getElementById('is_completed').checked = isCompleted;
            document.getElementById('submitBtn').textContent = 'Update';
            
            new bootstrap.Modal(document.getElementById('taskModal')).show();
        }
        
        function filterTasks(filterValue) {
            const currentUrl = new URL(window.location.href);
            currentUrl.searchParams.set('filter', filterValue);
            window.location.href = currentUrl.toString();
        }
        
        document.getElementById('taskModal').addEventListener('hidden.bs.modal', function() {
            document.getElementById('taskForm').reset();
            document.getElementById('modalTitle').textContent = 'Create New Task';
            document.getElementById('formAction').value = 'create';
            document.getElementById('submitBtn').textContent = 'Create';
        });
    </script>
</body>
</html>