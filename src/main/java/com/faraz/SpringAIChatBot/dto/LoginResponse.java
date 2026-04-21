package com.faraz.SpringAIChatBot.dto;

public class LoginResponse {
    private boolean success;
    private String message;
    private String sessionId;
    private String maskedValue;
    private String otpSentTo; // "email", "phone", or "both"
    private int otpExpiresIn;
    private int attemptsRemaining;

    public LoginResponse() {}

    public LoginResponse(boolean success, String message, String sessionId, String maskedValue,
                        String otpSentTo, int otpExpiresIn, int attemptsRemaining) {
        this.success = success;
        this.message = message;
        this.sessionId = sessionId;
        this.maskedValue = maskedValue;
        this.otpSentTo = otpSentTo;
        this.otpExpiresIn = otpExpiresIn;
        this.attemptsRemaining = attemptsRemaining;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getMaskedValue() {
        return maskedValue;
    }

    public void setMaskedValue(String maskedValue) {
        this.maskedValue = maskedValue;
    }

    public String getOtpSentTo() {
        return otpSentTo;
    }

    public void setOtpSentTo(String otpSentTo) {
        this.otpSentTo = otpSentTo;
    }

    public int getOtpExpiresIn() {
        return otpExpiresIn;
    }

    public void setOtpExpiresIn(int otpExpiresIn) {
        this.otpExpiresIn = otpExpiresIn;
    }

    public int getAttemptsRemaining() {
        return attemptsRemaining;
    }

    public void setAttemptsRemaining(int attemptsRemaining) {
        this.attemptsRemaining = attemptsRemaining;
    }
}