<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Lists - Task Manager</title>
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
            <h1 class="h2">Lists</h1>
            <button type="button" class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#listModal">
                <i class="fas fa-plus me-2"></i> New List
            </button>
        </div>
        
        <!-- Lists Grid -->
        <div class="row g-4">
            <c:forEach var="list" items="${lists}">
                <div class="col-md-4">
                    <div class="card h-100 shadow-sm">
                        <div class="card-header bg-white d-flex justify-content-between align-items-center">
                            <h5 class="card-title mb-0">${list.title}</h5>
                            <div>
                                <button class="btn btn-sm btn-outline-primary me-1" 
                                        onclick="editList(${list.id}, '${list.title}', '${list.description}')">
                                    <i class="fas fa-edit"></i>
                                </button>
                                <form action="lists" method="post" style="display:inline;">
                                    <input type="hidden" name="action" value="delete">
                                    <input type="hidden" name="id" value="${list.id}">
                                    <button type="submit" class="btn btn-sm btn-outline-danger" 
                                            onclick="return confirm('Are you sure?')">
                                        <i class="fas fa-trash"></i>
                                    </button>
                                </form>
                            </div>
                        </div>
                        <div class="card-body">
                            <p class="card-text text-muted">
                                ${not empty list.description ? list.description : 'No description'}
                            </p>
                            <p class="text-muted small">
                                <i class="fas fa-tasks"></i> ${list.taskCount} tasks
                            </p>
                        </div>
                    </div>
                </div>
            </c:forEach>
            
            <c:if test="${empty lists}">
                <div class="col-12">
                    <div class="alert alert-info text-center">
                        <i class="fas fa-info-circle"></i> No lists found. Create your first list!
                    </div>
                </div>
            </c:if>
        </div>
    </div>
    
    <!-- List Modal -->
    <div class="modal fade" id="listModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <form action="lists" method="post" id="listForm">
                    <div class="modal-header">
                        <h5 class="modal-title" id="modalTitle">Create New List</h5>
                        <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                    </div>
                    <div class="modal-body">
                        <input type="hidden" name="action" id="formAction" value="create">
                        <input type="hidden" name="id" id="listId">
                        
                        <div class="mb-3">
                            <label for="title" class="form-label">Title</label>
                            <input type="text" class="form-control" id="title" name="title" required>
                        </div>
                        
                        <div class="mb-3">
                            <label for="description" class="form-label">Description</label>
                            <textarea class="form-control" id="description" name="description" rows="3"></textarea>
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
        function editList(id, title, description) {
            document.getElementById('modalTitle').textContent = 'Edit List';
            document.getElementById('formAction').value = 'update';
            document.getElementById('listId').value = id;
            document.getElementById('title').value = title;
            document.getElementById('description').value = description || '';
            document.getElementById('submitBtn').textContent = 'Update';
            
            new bootstrap.Modal(document.getElementById('listModal')).show();
        }
        
        document.getElementById('listModal').addEventListener('hidden.bs.modal', function() {
            document.getElementById('listForm').reset();
            document.getElementById('modalTitle').textContent = 'Create New List';
            document.getElementById('formAction').value = 'create';
            document.getElementById('submitBtn').textContent = 'Create';
        });
    </script>
</body>
</html>