package com.example.taskmanagermemoryapp;

import androidx.room.Dao;
import androidx.room.Insert;

@Dao
public interface LoginHistoryDao {

    // Save login history record
    @Insert
    void insertLoginHistory(LoginHistoryEntity history);
}
