package com.taskmanager.servlet;

import com.taskmanager.dao.TaskDAO;
import com.taskmanager.dao.TaskListDAO;
import com.taskmanager.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private TaskListDAO listDAO;
    private TaskDAO taskDAO; 
    
    public void init() {
        listDAO = new TaskListDAO();
        taskDAO = new TaskDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.jsp"); 
            return;
        }
        
        User user = (User) session.getAttribute("user");
        
        try {
            int totalLists = listDAO.countListsByUserId(user.getId());
            int totalTasks = taskDAO.countTasksByUserId(user.getId());
            int completedTasks = taskDAO.countCompletedTasksByUserId(user.getId());
            int pendingTasks = taskDAO.countPendingTasksByUserId(user.getId());
            
            Map<String, Integer> stats = new HashMap<>();
            stats.put("totalLists", totalLists);
            stats.put("totalTasks", totalTasks);
            stats.put("completedTasks", completedTasks);
            stats.put("pendingTasks", pendingTasks);
            
            request.setAttribute("stats", stats);

            request.getRequestDispatcher("/views/dashboard.jsp").forward(request, response);
            
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading dashboard: " + e.getMessage());
            request.getRequestDispatcher("/views/dashboard.jsp").forward(request, response);
        }
    }
}