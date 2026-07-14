package com.example.taskmanagermemoryapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


public class ScoresActivity extends AppCompatActivity
        implements ScoreAdapter.OnScoreDeleteListener {

    private RecyclerView   recyclerViewScores;
    private TextView       textNoScores;
    private ScoreAdapter   adapter;
    private TaskRepository repository;

    private String currentUserEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scores);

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

        repository = new TaskRepository(getApplication());

        recyclerViewScores = findViewById(R.id.recyclerViewScores);
        textNoScores       = findViewById(R.id.textNoScores);

        adapter = new ScoreAdapter(this);
        recyclerViewScores.setAdapter(adapter);
        recyclerViewScores.setLayoutManager(new LinearLayoutManager(this));

        // Observe only scores for the current user
        repository.getScoresByUser(currentUserEmail).observe(this, scores -> {
            if (scores == null || scores.isEmpty()) {
                textNoScores.setVisibility(View.VISIBLE);
                recyclerViewScores.setVisibility(View.GONE);
            } else {
                textNoScores.setVisibility(View.GONE);
                recyclerViewScores.setVisibility(View.VISIBLE);
                adapter.setScores(scores);
            }
        });
    }

    @Override
    public void onDeleteScore(ScoreEntity score) {
        repository.deleteScore(score);
        Toast.makeText(this, "Score deleted", Toast.LENGTH_SHORT).show();
    }
}
