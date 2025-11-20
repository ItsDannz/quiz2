package com.taskmanager.servlet;

import com.taskmanager.dao.TaskListDAO;
import com.taskmanager.model.TaskList;
import com.taskmanager.model.User;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ListServlet extends HttpServlet {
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
        
        try {
            List<TaskList> lists = listDAO.getAllListsByUserId(user.getId());
            request.setAttribute("lists", lists);
            request.getRequestDispatcher("/views/lists.jsp").forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            request.setAttribute("error", "Error loading lists: " + e.getMessage());
            request.getRequestDispatcher("/views/lists.jsp").forward(request, response);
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
                createList(request, user);
                session.setAttribute("success", "List created successfully");
            } else if ("update".equals(action)) {
                updateList(request, user);
                session.setAttribute("success", "List updated successfully");
            } else if ("delete".equals(action)) {
                deleteList(request, user);
                session.setAttribute("success", "List deleted successfully");
            }
            
            response.sendRedirect("lists");
        } catch (SQLException e) {
            e.printStackTrace();
            session.setAttribute("error", "Error: " + e.getMessage());
            response.sendRedirect("lists");
        }
    }
    
    private void createList(HttpServletRequest request, User user) throws SQLException {
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        
        TaskList list = new TaskList();
        list.setTitle(title);
        list.setDescription(description);
        list.setUserId(user.getId());
        
        listDAO.createList(list);
    }
    
    private void updateList(HttpServletRequest request, User user) throws SQLException {
        int id = Integer.parseInt(request.getParameter("id"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        
        TaskList list = listDAO.getListById(id);
        
        if (list != null && list.getUserId() == user.getId()) {
            list.setTitle(title);
            list.setDescription(description);
            listDAO.updateList(list);
        } else {
            throw new SQLException("Unauthorized action");
        }
    }
    
    private void deleteList(HttpServletRequest request, User user) throws SQLException {
        int id = Integer.parseInt(request.getParameter("id"));
        
        TaskList list = listDAO.getListById(id);
        
        if (list != null && list.getUserId() == user.getId()) {
            listDAO.deleteList(id, user.getId());
        } else {
            throw new SQLException("Unauthorized action");
        }
    }
}