package com.taskmanager.dao;

import com.taskmanager.model.Task;
import com.taskmanager.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    
    public List<Task> getAllTasksByUserId(int userId, String search, String filter) 
            throws SQLException {
        List<Task> tasks = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
            "SELECT t.*, l.title as list_title " +
            "FROM tasks t " +
            "INNER JOIN lists l ON t.list_id = l.id " +
            "WHERE l.user_id = ? "
        );
        
        if (search != null && !search.isEmpty()) {
            sql.append("AND (t.title LIKE ? OR t.description LIKE ?) ");
        }
        
        if (filter != null && !filter.equals("all")) {
            if (filter.equals("completed")) {
                sql.append("AND t.is_completed = 1 ");
            } else if (filter.equals("pending")) {
                sql.append("AND t.is_completed = 0 ");
            }
        }
        
        sql.append("ORDER BY t.created_at DESC");
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql.toString())) {
            
            int paramIndex = 1;
            stmt.setInt(paramIndex++, userId);
            
            if (search != null && !search.isEmpty()) {
                String searchPattern = "%" + search + "%";
                stmt.setString(paramIndex++, searchPattern);
                stmt.setString(paramIndex++, searchPattern);
            }
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                Task task = extractTaskFromResultSet(rs);
                tasks.add(task);
            }
        }
        return tasks;
    }
    
    public Task getTaskById(int id) throws SQLException {
        String sql = "SELECT t.*, l.title as list_title " +
                    "FROM tasks t " +
                    "INNER JOIN lists l ON t.list_id = l.id " +
                    "WHERE t.id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return extractTaskFromResultSet(rs);
            }
        }
        return null;
    }
    
    public boolean createTask(Task task) throws SQLException {
        String sql = "INSERT INTO tasks (title, description, is_completed, due_date, " +
                    "list_id, created_at, updated_at) VALUES (?, ?, ?, ?, ?, NOW(), NOW())";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, task.getTitle());
            stmt.setString(2, task.getDescription());
            stmt.setBoolean(3, task.isCompleted());
            stmt.setDate(4, task.getDueDate());
            stmt.setInt(5, task.getListId());
            
            int affected = stmt.executeUpdate();
            
            if (affected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    task.setId(rs.getInt(1));
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean updateTask(Task task) throws SQLException {
        String sql = "UPDATE tasks SET title = ?, description = ?, is_completed = ?, " +
                    "due_date = ?, list_id = ?, updated_at = NOW() WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, task.getTitle());
            stmt.setString(2, task.getDescription());
            stmt.setBoolean(3, task.isCompleted());
            stmt.setDate(4, task.getDueDate());
            stmt.setInt(5, task.getListId());
            stmt.setInt(6, task.getId());
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteTask(int id) throws SQLException {
        String sql = "DELETE FROM tasks WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }
    
    public int countTasksByUserId(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM tasks t " +
                    "INNER JOIN lists l ON t.list_id = l.id " +
                    "WHERE l.user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
        }
        return 0;
    }
    
    public int countCompletedTasksByUserId(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM tasks t " +
                    "INNER JOIN lists l ON t.list_id = l.id " +
                    "WHERE l.user_id = ? AND t.is_completed = 1";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
        }
        return 0;
    }
    
    public int countPendingTasksByUserId(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM tasks t " +
                    "INNER JOIN lists l ON t.list_id = l.id " +
                    "WHERE l.user_id = ? AND t.is_completed = 0";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
        }
        return 0;
    }
    
    private Task extractTaskFromResultSet(ResultSet rs) throws SQLException {
        Task task = new Task();
        task.setId(rs.getInt("id"));
        task.setTitle(rs.getString("title"));
        task.setDescription(rs.getString("description"));
        task.setCompleted(rs.getBoolean("is_completed"));
        task.setDueDate(rs.getDate("due_date"));
        task.setListId(rs.getInt("list_id"));
        task.setListTitle(rs.getString("list_title"));
        task.setCreatedAt(rs.getTimestamp("created_at"));
        task.setUpdatedAt(rs.getTimestamp("updated_at"));
        return task;
    }
}