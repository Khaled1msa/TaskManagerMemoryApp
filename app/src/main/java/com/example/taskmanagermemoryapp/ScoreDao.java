package com.example.taskmanagermemoryapp;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ScoreDao {

    @Insert
    void insert(ScoreEntity score);

    @Delete
    void delete(ScoreEntity score);

    // Get scores for a specific user sorted by fewest moves first
    @Query("SELECT * FROM scores WHERE userEmail = :userEmail ORDER BY moves ASC")
    LiveData<List<ScoreEntity>> getScoresByUser(String userEmail);
}
