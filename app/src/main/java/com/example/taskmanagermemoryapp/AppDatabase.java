package com.example.taskmanagermemoryapp;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;


@Database(
    entities  = {TaskEntity.class, ScoreEntity.class, UserEntity.class, LoginHistoryEntity.class},
    version   = 3,
    exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    // The single shared instance of the database
    private static AppDatabase instance;

    // Room generates implementations for these
    public abstract TaskDao  taskDao();
    public abstract ScoreDao scoreDao();
    public abstract UserDao  userDao();
    public abstract LoginHistoryDao loginHistoryDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "task_manager_db"
            )
            .fallbackToDestructiveMigration()
            .build();
        }
        return instance;
    }
}
