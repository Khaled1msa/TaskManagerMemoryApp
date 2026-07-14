package com.example.taskmanagermemoryapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class TaskActivity extends AppCompatActivity
        implements TaskAdapter.OnTaskListener {

    private EditText    editTaskTitle, editTaskDescription, editSearch;
    private Button      buttonAddTask, buttonSearch;
    private RecyclerView recyclerViewTasks;
    private TextView    textNoTasks;

    private TaskAdapter    adapter;
    private TaskRepository repository;
    private TaskHelper     taskHelper;

    private String currentUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task);

        // Get currentUserEmail from Intent or SharedPreferences
        currentUserEmail = getIntent().getStringExtra("userEmail");
        if (currentUserEmail == null || currentUserEmail.isEmpty()) {
            SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
            currentUserEmail = prefs.getString("userEmail", null);
        }

        // If userEmail is missing, redirect to LoginActivity
        if (currentUserEmail == null) {
            Intent loginIntent = new Intent(this, LoginActivity.class);
            loginIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(loginIntent);
            finish();
            return;
        }

        taskHelper = new TaskHelper();
        repository = new TaskRepository(getApplication());

        editTaskTitle       = findViewById(R.id.editTaskTitle);
        editTaskDescription = findViewById(R.id.editTaskDescription);
        editSearch          = findViewById(R.id.editSearch);
        buttonAddTask       = findViewById(R.id.buttonAddTask);
        buttonSearch        = findViewById(R.id.buttonSearch);
        recyclerViewTasks   = findViewById(R.id.recyclerViewTasks);
        textNoTasks         = findViewById(R.id.textNoTasks);

        // Setup RecyclerView
        adapter = new TaskAdapter(this);
        recyclerViewTasks.setAdapter(adapter);
        recyclerViewTasks.setLayoutManager(new LinearLayoutManager(this));

        // Observe only tasks for the current user
        repository.getTasksByUser(currentUserEmail).observe(this, tasks -> {
            if (tasks != null) {
                adapter.setTasks(tasks);

                if (tasks.isEmpty()) {
                    textNoTasks.setVisibility(View.VISIBLE);
                    recyclerViewTasks.setVisibility(View.GONE);
                } else {
                    textNoTasks.setVisibility(View.GONE);
                    recyclerViewTasks.setVisibility(View.VISIBLE);
                }
            }
        });

        buttonAddTask.setOnClickListener(v -> addTask());
        buttonSearch.setOnClickListener(v -> searchTasks());
    }

    private void addTask() {
        String title       = editTaskTitle.getText().toString().trim();
        String description = editTaskDescription.getText().toString().trim();

        if (!taskHelper.isValidTask(title)) {
            editTaskTitle.setError("Task title cannot be empty");
            editTaskTitle.requestFocus();
            return;
        }

        String formattedTitle = taskHelper.formatTaskTitle(title);

        // Insert new task with userEmail
        TaskEntity newTask = new TaskEntity(formattedTitle, description, false, currentUserEmail);
        repository.insertTask(newTask);

        editTaskTitle.setText("");
        editTaskDescription.setText("");
        Toast.makeText(this, "Task added!", Toast.LENGTH_SHORT).show();
    }

    private void searchTasks() {
        String query = editSearch.getText().toString().trim();

        if (query.isEmpty()) {
            // If search is empty, go back to regular user tasks observer
            repository.getTasksByUser(currentUserEmail).observe(this, tasks -> adapter.setTasks(tasks));
            return;
        }

        // Filter search results by userEmail as well
        repository.searchTasksByUser(currentUserEmail, query).observe(this, tasks -> {
            adapter.setTasks(tasks);
            if (tasks.isEmpty()) {
                Toast.makeText(this, "No tasks found for: " + query, Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDeleteTask(TaskEntity task) {
        repository.deleteTask(task);
        Toast.makeText(this, "Task deleted", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onToggleComplete(TaskEntity task, boolean isChecked) {
        task.setCompleted(isChecked);
        repository.updateTask(task);
        String msg = isChecked ? "Task completed!" : "Task marked as incomplete";
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
