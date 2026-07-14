package com.example.taskmanagermemoryapp;

import androidx.room.Entity;
import androidx.room.PrimaryKey;


@Entity(tableName = "scores")
public class ScoreEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String playerName;
    private int    moves;
    private String date;
    private String userEmail;

    // Constructor
    public ScoreEntity(String playerName, int moves, String date, String userEmail) {
        this.playerName = playerName;
        this.moves      = moves;
        this.date       = date;
        this.userEmail  = userEmail;
    }

    // Getters and Setters
    public int    getId()                 { return id;           }
    public void   setId(int id)           { this.id = id;        }
    public String getPlayerName()         { return playerName;   }
    public void   setPlayerName(String n) { this.playerName = n; }
    public int    getMoves()              { return moves;        }
    public void   setMoves(int m)         { this.moves = m;      }
    public String getDate()               { return date;         }
    public void   setDate(String d)       { this.date = d;       }
    public String getUserEmail()          { return userEmail;    }
    public void   setUserEmail(String e)  { this.userEmail = e;  }
}
