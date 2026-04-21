package com.faraz.SpringAIChatBot.dto;

import java.time.ZonedDateTime;

public class TokenValidationResponse {
    private boolean valid;
    private String userId;
    private ZonedDateTime expiresAt;

    public TokenValidationResponse() {}

    public TokenValidationResponse(boolean valid, String userId, ZonedDateTime expiresAt) {
        this.valid = valid;
        this.userId = userId;
        this.expiresAt = expiresAt;
    }

    // Getters and Setters
    public boolean isValid() {
        return valid;
    }

    public void setValid(boolean valid) {
        this.valid = valid;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public ZonedDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(ZonedDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }
}