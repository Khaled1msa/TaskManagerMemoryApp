package com.example.taskmanagermemoryapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView textWelcome, textAge;
    private Button buttonTask, buttonGame, buttonScores, buttonLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textWelcome = findViewById(R.id.textWelcome);
        textAge = findViewById(R.id.textAge);
        buttonTask = findViewById(R.id.buttonTask);
        buttonGame = findViewById(R.id.buttonGame);
        buttonScores = findViewById(R.id.buttonScores);
        buttonLogout = findViewById(R.id.buttonLogout);

        // Read userName, userAge, and userEmail from Intent
        String userName = getIntent().getStringExtra("userName");
        int userAge = getIntent().getIntExtra("userAge", -1);
        String userEmail = getIntent().getStringExtra("userEmail");

        // If not in Intent, read from SharedPreferences
        SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);

        if (userName == null || userName.trim().isEmpty()) {
            userName = prefs.getString("userName", null);
        }

        if (userAge == -1) {
            userAge = prefs.getInt("userAge", -1);
        }

        if (userEmail == null || userEmail.trim().isEmpty()) {
            userEmail = prefs.getString("userEmail", null);
        }

        // Redirect to Login if session is missing
        if (userName == null || userAge == -1 || userEmail == null) {
            Intent loginIntent = new Intent(MainActivity.this, LoginActivity.class);
            loginIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(loginIntent);
            finish();
            return;
        }

        // Display user data
        textWelcome.setText("Welcome, " + userName);
        textAge.setText("Age: " + userAge);

        final String finalUserName = userName;
        final int finalUserAge = userAge;
        final String finalUserEmail = userEmail;

        // Button 1: Go to Task Management
        buttonTask.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, TaskActivity.class);
            intent.putExtra("userName", finalUserName);
            intent.putExtra("userAge", finalUserAge);
            intent.putExtra("userEmail", finalUserEmail);
            startActivity(intent);
        });

        // Button 2: Go to Memory Game
        buttonGame.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, MemoryGameActivity.class);
            intent.putExtra("userName", finalUserName);
            intent.putExtra("userAge", finalUserAge);
            intent.putExtra("userEmail", finalUserEmail);
            startActivity(intent);
        });

        // Button 3: Go to Scores
        buttonScores.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ScoresActivity.class);
            intent.putExtra("userName", finalUserName);
            intent.putExtra("userAge", finalUserAge);
            intent.putExtra("userEmail", finalUserEmail);
            startActivity(intent);
        });

        // Button 4: Logout
        buttonLogout.setOnClickListener(v -> {
            // Clear SharedPreferences session
            SharedPreferences.Editor editor = prefs.edit();
            editor.clear();
            editor.apply();

            // Return to LoginActivity and clear back stack
            Intent intent = new Intent(MainActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
