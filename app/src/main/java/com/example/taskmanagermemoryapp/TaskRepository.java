package com.example.taskmanagermemoryapp;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class TaskRepository {

    private final TaskDao  taskDao;
    private final ScoreDao scoreDao;

    // Runs database operations in background
    private final ExecutorService executor;

    public TaskRepository(Application application) {
        AppDatabase db = AppDatabase.getInstance(application);
        taskDao   = db.taskDao();
        scoreDao  = db.scoreDao();
        executor  = Executors.newSingleThreadExecutor();
    }

    // ── Task operations ───────────────────────────────────────────────────────

    public void insertTask(TaskEntity task) {
        executor.execute(() -> taskDao.insert(task));
    }

    public void updateTask(TaskEntity task) {
        executor.execute(() -> taskDao.update(task));
    }

    public void deleteTask(TaskEntity task) {
        executor.execute(() -> taskDao.delete(task));
    }

    public LiveData<List<TaskEntity>> getTasksByUser(String userEmail) {
        return taskDao.getTasksByUser(userEmail);
    }

    public LiveData<List<TaskEntity>> searchTasksByUser(String userEmail, String query) {
        return taskDao.searchTasksByUser(userEmail, query);
    }

    // ── Score operations ──────────────────────────────────────────────────────

    public void insertScore(ScoreEntity score) {
        executor.execute(() -> scoreDao.insert(score));
    }

    public void deleteScore(ScoreEntity score) {
        executor.execute(() -> scoreDao.delete(score));
    }

    public LiveData<List<ScoreEntity>> getScoresByUser(String userEmail) {
        return scoreDao.getScoresByUser(userEmail);
    }
}
