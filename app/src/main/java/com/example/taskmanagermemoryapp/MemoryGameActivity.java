package com.example.taskmanagermemoryapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;


public class MemoryGameActivity extends AppCompatActivity {

    private GridLayout gridLayout;
    private TextView   textMoves;
    private Button     buttonNewGame, buttonViewScores;

    private final List<Button>     cardButtons = new ArrayList<>();
    private final List<MemoryCard> cards       = new ArrayList<>();

    private int     moves               = 0;
    private int     matchedPairs        = 0;
    private int     firstSelectedIndex  = -1;
    private int     secondSelectedIndex = -1;
    private boolean isChecking          = false;

    private String         playerName;
    private String         currentUserEmail;
    private TaskRepository repository;

    // 8 pairs of letters = 16 cards total
    private static final String[] CARD_VALUES = {
        "A","A","B","B","C","C","D","D",
        "E","E","F","F","G","G","H","H"
    };

    // Card colors as ARGB integers
    private static final int COLOR_HIDDEN   = 0xFF1565C0; // Dark blue  - face down
    private static final int COLOR_REVEALED = 0xFFFFA726; // Orange     - face up
    private static final int COLOR_MATCHED  = 0xFF4CAF50; // Green      - matched

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_memory_game);

        playerName = getIntent().getStringExtra("userName");
        if (playerName == null || playerName.isEmpty()) {
            SharedPreferences prefs = getSharedPreferences("UserSession", MODE_PRIVATE);
            playerName = prefs.getString("userName", "Player");
        }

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

        gridLayout       = findViewById(R.id.gridLayout);
        textMoves        = findViewById(R.id.textMoves);
        buttonNewGame    = findViewById(R.id.buttonNewGame);
        buttonViewScores = findViewById(R.id.buttonViewScores);

        buttonNewGame.setOnClickListener(v -> setupGame());
        buttonViewScores.setOnClickListener(v -> {
            Intent intent = new Intent(MemoryGameActivity.this, ScoresActivity.class);
            intent.putExtra("userName", playerName);
            intent.putExtra("userEmail", currentUserEmail);
            intent.putExtra("userAge", getIntent().getIntExtra("userAge", -1));
            startActivity(intent);
        });

        setupGame();
    }

    // Initialize or reset the game
    private void setupGame() {
        moves               = 0;
        matchedPairs        = 0;
        firstSelectedIndex  = -1;
        secondSelectedIndex = -1;
        isChecking          = false;

        cardButtons.clear();
        cards.clear();
        gridLayout.removeAllViews();
        updateMovesDisplay();

        // Shuffle the 16 card values randomly
        List<String> shuffled = new ArrayList<>(Arrays.asList(CARD_VALUES));
        Collections.shuffle(shuffled);

        // Create 16 buttons (4x4 grid)
        for (int i = 0; i < 16; i++) {
            MemoryCard card = new MemoryCard(shuffled.get(i)); // OOP custom class
            cards.add(card);

            Button btn = new Button(this);
            btn.setText("?");
            btn.setTextSize(22f);
            btn.setBackgroundColor(COLOR_HIDDEN);
            btn.setTextColor(0xFFFFFFFF);

            // Equal-sized grid cells
            GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                    GridLayout.spec(GridLayout.UNDEFINED, 1f),
                    GridLayout.spec(GridLayout.UNDEFINED, 1f)
            );
            params.width  = 0;
            params.height = 0;
            params.setMargins(5, 5, 5, 5);
            btn.setLayoutParams(params);

            final int index = i;
            btn.setOnClickListener(v -> onCardClick(index));

            gridLayout.addView(btn);
            cardButtons.add(btn);
        }
    }

    // Handle card click
    private void onCardClick(int index) {
        if (isChecking) return; // Wait until current check is done

        MemoryCard card = cards.get(index);

        // Ignore already matched or revealed cards
        if (card.isMatched() || card.isRevealed()) return;

        // Reveal the card
        card.reveal();
        cardButtons.get(index).setText(card.getValue());
        cardButtons.get(index).setBackgroundColor(COLOR_REVEALED);

        if (firstSelectedIndex == -1) {
            // First card selected
            firstSelectedIndex = index;
        } else {
            // Second card selected - check for match
            secondSelectedIndex = index;
            moves++;
            updateMovesDisplay();
            checkForMatch();
        }
    }

    // Compare the two selected cards
    private void checkForMatch() {
        isChecking = true;

        MemoryCard firstCard  = cards.get(firstSelectedIndex);
        MemoryCard secondCard = cards.get(secondSelectedIndex);

        if (firstCard.getValue().equals(secondCard.getValue())) {
            // MATCH - mark both cards permanently
            firstCard.markMatched();
            secondCard.markMatched();

            cardButtons.get(firstSelectedIndex).setText("V");
            cardButtons.get(firstSelectedIndex).setBackgroundColor(COLOR_MATCHED);
            cardButtons.get(secondSelectedIndex).setText("V");
            cardButtons.get(secondSelectedIndex).setBackgroundColor(COLOR_MATCHED);

            matchedPairs++;
            firstSelectedIndex  = -1;
            secondSelectedIndex = -1;
            isChecking          = false;

            if (matchedPairs == 8) onGameWon(); // All pairs matched

        } else {
            // NO MATCH - hide both cards after 1 second delay
            final int firstIdx  = firstSelectedIndex;
            final int secondIdx = secondSelectedIndex;

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                cards.get(firstIdx).hide();
                cards.get(secondIdx).hide();
                cardButtons.get(firstIdx).setText("?");
                cardButtons.get(secondIdx).setText("?");
                cardButtons.get(firstIdx).setBackgroundColor(COLOR_HIDDEN);
                cardButtons.get(secondIdx).setBackgroundColor(COLOR_HIDDEN);
                firstSelectedIndex  = -1;
                secondSelectedIndex = -1;
                isChecking          = false;
            }, 1000); // 1000ms = 1 second
        }
    }

    // Called when all 8 pairs are matched
    private void onGameWon() {
        // Save score to Room Database with userEmail
        String date = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
                .format(new Date());
        ScoreEntity score = new ScoreEntity(playerName, moves, date, currentUserEmail);
        repository.insertScore(score);

        // Show win dialog
        new AlertDialog.Builder(this)
                .setTitle("You Won!")
                .setMessage("Congratulations, " + playerName + "!\n"
                        + "You finished in " + moves + " moves.\n"
                        + "Your score has been saved!")
                .setPositiveButton("Play Again", (dialog, which) -> setupGame())
                .setNegativeButton("View Scores", (dialog, which) -> {
                    Intent intent = new Intent(MemoryGameActivity.this, ScoresActivity.class);
                    intent.putExtra("userName", playerName);
                    intent.putExtra("userEmail", currentUserEmail);
                    intent.putExtra("userAge", getIntent().getIntExtra("userAge", -1));
                    startActivity(intent);
                })
                .setCancelable(false)
                .show();
    }

    private void updateMovesDisplay() {
        textMoves.setText("Moves: " + moves);
    }
}
