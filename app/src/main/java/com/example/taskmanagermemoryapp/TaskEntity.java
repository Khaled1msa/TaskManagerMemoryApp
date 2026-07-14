package com.example.taskmanagermemoryapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class TaskEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String  title;
    private String  description;
    private boolean isCompleted;
    private String  userEmail;

    // Constructor
    public TaskEntity(String title, String description, boolean isCompleted, String userEmail) {
        this.title       = title;
        this.description = description;
        this.isCompleted = isCompleted;
        this.userEmail   = userEmail;
    }

    // Getters and Setters (required by Room)
    public int     getId()                  { return id;          }
    public void    setId(int id)            { this.id = id;       }
    public String  getTitle()               { return title;       }
    public void    setTitle(String t)       { this.title = t;     }
    public String  getDescription()         { return description; }
    public void    setDescription(String d) { this.description = d; }
    public boolean isCompleted()            { return isCompleted; }
    public void    setCompleted(boolean c)  { this.isCompleted = c; }
    public String  getUserEmail()           { return userEmail;   }
    public void    setUserEmail(String e)   { this.userEmail = e; }
}
