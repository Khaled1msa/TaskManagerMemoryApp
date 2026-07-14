package com.example.taskmanagermemoryapp;


public class MemoryCard {

    private String  value;
    private boolean isMatched;
    private boolean isRevealed;

    // Constructor
    public MemoryCard(String value) {
        this.value      = value;
        this.isMatched  = false;
        this.isRevealed = false;
    }

    // Flip the card face-up
    public void reveal() {
        this.isRevealed = true;
    }

    // Flip the card face-down
    public void hide() {
        this.isRevealed = false;
    }

    // Mark as permanently matched (stays face-up)
    public void markMatched() {
        this.isMatched  = true;
        this.isRevealed = true;
    }

    // Getters
    public String  getValue()   { return value;      }
    public boolean isMatched()  { return isMatched;  }
    public boolean isRevealed() { return isRevealed; }
}
