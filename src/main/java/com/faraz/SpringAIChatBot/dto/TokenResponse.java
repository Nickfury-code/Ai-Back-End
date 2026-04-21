package com.faraz.SpringAIChatBot.dto;

public class TokenResponse {
    private boolean success;
    private String token;
    private int expiresIn;

    public TokenResponse() {}

    public TokenResponse(boolean success, String token, int expiresIn) {
        this.success = success;
        this.token = token;
        this.expiresIn = expiresIn;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public int getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(int expiresIn) {
        this.expiresIn = expiresIn;
    }
}