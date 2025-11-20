package com.taskmanager.model;

import java.sql.Timestamp;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
    private Timestamp emailVerifiedAt;
    private String rememberToken;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    public User() {}
    
    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }
    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public Timestamp getEmailVerifiedAt() { return emailVerifiedAt; }
    public void setEmailVerifiedAt(Timestamp emailVerifiedAt) { 
        this.emailVerifiedAt = emailVerifiedAt; 
    }
    
    public String getRememberToken() { return rememberToken; }
    public void setRememberToken(String rememberToken) { 
        this.rememberToken = rememberToken; 
    }
    
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    
    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }
}