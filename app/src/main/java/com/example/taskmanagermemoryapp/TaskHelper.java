package com.example.taskmanagermemoryapp;


public class TaskHelper {

    // Returns true if the title is not null or empty
    public boolean isValidTask(String title) {
        return title != null && !title.trim().isEmpty();
    }

    // Trims spaces and capitalizes the first letter
    // Example: "  buy milk  " -> "Buy milk"
    public String formatTaskTitle(String title) {
        if (title == null || title.trim().isEmpty()) return title;
        String trimmed = title.trim();
        return trimmed.substring(0, 1).toUpperCase() + trimmed.substring(1);
    }
}
