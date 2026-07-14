package com.example.taskmanagermemoryapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Entity to save every successful login attempt
@Entity(tableName = "login_history")
public class LoginHistoryEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String userEmail;
    private String userName;
    private String loginTime;

    public LoginHistoryEntity(String userEmail, String userName, String loginTime) {
        this.userEmail = userEmail;
        this.userName = userName;
        this.loginTime = loginTime;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getLoginTime() { return loginTime; }
    public void setLoginTime(String loginTime) { this.loginTime = loginTime; }
}
