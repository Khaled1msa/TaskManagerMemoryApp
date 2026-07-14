package com.example.taskmanagermemoryapp;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;


@Dao
public interface TaskDao {

    @Insert
    void insert(TaskEntity task);

    @Update
    void update(TaskEntity task);

    @Delete
    void delete(TaskEntity task);

    // Get tasks by user email, newest first
    @Query("SELECT * FROM tasks WHERE userEmail = :userEmail ORDER BY id DESC")
    LiveData<List<TaskEntity>> getTasksByUser(String userEmail);

    // Search tasks by user email and title
    @Query("SELECT * FROM tasks WHERE userEmail = :userEmail AND title LIKE '%' || :query || '%' ORDER BY id DESC")
    LiveData<List<TaskEntity>> searchTasksByUser(String userEmail, String query);
}
