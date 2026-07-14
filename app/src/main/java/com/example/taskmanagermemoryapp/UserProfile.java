package com.example.taskmanagermemoryapp;


public class UserProfile {

    private String name;
    private int age;

    // Constructor
    public UserProfile(String name, int age) {
        this.name = name;
        this.age  = age;
    }

    // Returns a formatted welcome message
    public String getWelcomeMessage() {
        return "Welcome, " + name + "!\nAge: " + age;
    }

    // Returns true if the user is 18 or older
    public boolean isAdult() {
        return age >= 18;
    }

    // Getters
    public String getName() { return name; }
    public int    getAge()  { return age;  }
}
