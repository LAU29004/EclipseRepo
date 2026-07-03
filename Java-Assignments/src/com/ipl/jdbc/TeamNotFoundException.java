package com.ipl.jdbc;

public class TeamNotFoundException extends Exception {
    
    // Default constructor
    public TeamNotFoundException() {
        super();
    }

    // Constructor that accepts a custom error message
    public TeamNotFoundException(String message) {
        super(message);
    }
}
