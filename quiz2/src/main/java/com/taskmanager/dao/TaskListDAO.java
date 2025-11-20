package com.taskmanager.dao;

import com.taskmanager.model.TaskList;
import com.taskmanager.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskListDAO {
    
    public List<TaskList> getAllListsByUserId(int userId) throws SQLException {
        List<TaskList> lists = new ArrayList<>();
        String sql = "SELECT l.*, COUNT(t.id) as task_count " +
                    "FROM lists l LEFT JOIN tasks t ON l.id = t.list_id " +
                    "WHERE l.user_id = ? " +
                    "GROUP BY l.id " +
                    "ORDER BY l.created_at DESC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                TaskList list = new TaskList();
                list.setId(rs.getInt("id"));
                list.setTitle(rs.getString("title"));
                list.setDescription(rs.getString("description"));
                list.setUserId(rs.getInt("user_id"));
                list.setCreatedAt(rs.getTimestamp("created_at"));
                list.setUpdatedAt(rs.getTimestamp("updated_at"));
                list.setTaskCount(rs.getInt("task_count"));
                lists.add(list);
            }
        }
        return lists;
    }
    
    public TaskList getListById(int id) throws SQLException {
        String sql = "SELECT * FROM lists WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                TaskList list = new TaskList();
                list.setId(rs.getInt("id"));
                list.setTitle(rs.getString("title"));
                list.setDescription(rs.getString("description"));
                list.setUserId(rs.getInt("user_id"));
                list.setCreatedAt(rs.getTimestamp("created_at"));
                list.setUpdatedAt(rs.getTimestamp("updated_at"));
                return list;
            }
        }
        return null;
    }
    
    public boolean createList(TaskList list) throws SQLException {
        String sql = "INSERT INTO lists (title, description, user_id, created_at, updated_at) " +
                    "VALUES (?, ?, ?, NOW(), NOW())";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, list.getTitle());
            stmt.setString(2, list.getDescription());
            stmt.setInt(3, list.getUserId());
            
            int affected = stmt.executeUpdate();
            
            if (affected > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    list.setId(rs.getInt(1));
                }
                return true;
            }
        }
        return false;
    }
    
    public boolean updateList(TaskList list) throws SQLException {
        String sql = "UPDATE lists SET title = ?, description = ?, updated_at = NOW() " +
                    "WHERE id = ? AND user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, list.getTitle());
            stmt.setString(2, list.getDescription());
            stmt.setInt(3, list.getId());
            stmt.setInt(4, list.getUserId());
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public boolean deleteList(int id, int userId) throws SQLException {
        String sql = "DELETE FROM lists WHERE id = ? AND user_id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            stmt.setInt(2, userId);
            
            return stmt.executeUpdate() > 0;
        }
    }
    
    public int countListsByUserId(int userId) throws SQLException {
        String sql = "SELECT COUNT(*) as count FROM lists WHERE user_id = ?";
        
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
}