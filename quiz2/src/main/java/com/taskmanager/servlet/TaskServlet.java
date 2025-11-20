package com.taskmanager.servlet;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.dao.TaskListDAO;
import com.taskmanager.model.Task;
import com.taskmanager.model.TaskList;
import com.taskmanager.model.User;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

public class TaskServlet extends HttpServlet {
    private TaskDAO taskDAO = new TaskDAO();
    private TaskListDAO listDAO = new TaskListDAO();
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        String search = request.getParameter("search");
        String filter = request.getParameter("filter");
        
        if (filter == null) filter = "all";
        
        try {
            List<Task> tasks = taskDAO.getAllTasksByUserId(user.getId(), search, filter);
            List<TaskList> lists = listDAO.getAllListsByUserId(user.getId());
            
            request.setAttribute("tasks", tasks);
            request.setAttribute("lists", lists);
            request.setAttribute("search", search != null ? search : "");
            request.setAttribute("filter", filter);
            
            request.getRequestDispatcher("/views/tasks.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading tasks: " + e.getMessage());
            request.getRequestDispatcher("/views/tasks.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        String action = request.getParameter("action");
        
        try {
            if ("create".equals(action)) {
                createTask(request, user);
                session.setAttribute("success", "Task created successfully");
            } else if ("update".equals(action)) {
                updateTask(request, user);
                session.setAttribute("success", "Task updated successfully");
            } else if ("delete".equals(action)) {
                deleteTask(request, user);
                session.setAttribute("success", "Task deleted successfully");
            }
            
            response.sendRedirect("tasks");
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Error: " + e.getMessage());
            response.sendRedirect("tasks");
        }
    }
    
    private void createTask(HttpServletRequest request, User user) throws SQLException {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        int listId = Integer.parseInt(request.getParameter("list_id"));
        String dueDateStr = request.getParameter("due_date");
        boolean isCompleted = request.getParameter("is_completed") != null;
        
        TaskList list = listDAO.getListById(listId);
        if (list == null || list.getUserId() != user.getId()) {
            throw new SQLException("Unauthorized action");
        }
        
        Task task = new Task();
        task.setTitle(title);
        task.setDescription(description);
        task.setListId(listId);
        task.setCompleted(isCompleted);
        
        if (dueDateStr != null && !dueDateStr.isEmpty()) {
            task.setDueDate(Date.valueOf(dueDateStr));
        }
        
        taskDAO.createTask(task);
    }
    
    private void updateTask(HttpServletRequest request, User user) throws SQLException {
        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        int listId = Integer.parseInt(request.getParameter("list_id"));
        String dueDateStr = request.getParameter("due_date");
        boolean isCompleted = request.getParameter("is_completed") != null;
        
        Task existingTask = taskDAO.getTaskById(id);
        TaskList list = listDAO.getListById(existingTask.getListId());
        
        if (existingTask == null || list == null || list.getUserId() != user.getId()) {
            throw new SQLException("Unauthorized action");
        }
        
        TaskList newList = listDAO.getListById(listId);
        if (newList == null || newList.getUserId() != user.getId()) {
            throw new SQLException("Unauthorized action");
        }
        
        existingTask.setTitle(title);
        existingTask.setDescription(description);
        existingTask.setListId(listId);
        existingTask.setCompleted(isCompleted);
        
        if (dueDateStr != null && !dueDateStr.isEmpty()) {
            existingTask.setDueDate(Date.valueOf(dueDateStr));
        } else {
            existingTask.setDueDate(null);
        }
        
        taskDAO.updateTask(existingTask);
    }
    
    private void deleteTask(HttpServletRequest request, User user) throws SQLException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        Task task = taskDAO.getTaskById(id);
        TaskList list = listDAO.getListById(task.getListId());
        
        if (task != null && list != null && list.getUserId() == user.getId()) {
            taskDAO.deleteTask(id);
        } else {
            throw new SQLException("Unauthorized action");
        }
    }
}