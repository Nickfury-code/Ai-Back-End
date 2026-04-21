package com.faraz.SpringAIChatBot.dto;

public class ResendOtpRequest {
    private String sessionId;

    public ResendOtpRequest() {}

    public ResendOtpRequest(String sessionId) {
        this.sessionId = sessionId;
    }

    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}