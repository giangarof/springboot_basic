package com.planets.app.exception;

public class PlanetErrorResponse {
    private int status;
    private String message;
    private long timestamp;

    public PlanetErrorResponse(int status, String message, long timestamp) {
        this.status = status;
        this.message = message;
        this.timestamp = timestamp;

    }

    // Getters
    public int getStatus() {
        return status;
    }
    public String getMessage() {
        return message;
    }
    public long getTimestamp() {
        return timestamp;
    }

    // Setters
    public void setStatus(int status) {
        this.status = status;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public void setTimestamp(long timestamp) {
        this.timestamp = timestamp;
    }
}
