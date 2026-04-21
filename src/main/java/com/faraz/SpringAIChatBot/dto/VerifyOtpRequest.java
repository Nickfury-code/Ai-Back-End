package com.faraz.SpringAIChatBot.dto;

public class VerifyOtpRequest {
    private String sessionId;
    private String otp; // 6-digit OTP
    private boolean rememberMe;

    public VerifyOtpRequest() {}

    public VerifyOtpRequest(String sessionId, String otp, boolean rememberMe) {
        this.sessionId = sessionId;
        this.otp = otp;
        this.rememberMe = rememberMe;
    }

    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public boolean isRememberMe() {
        return rememberMe;
    }

    public void setRememberMe(boolean rememberMe) {
        this.rememberMe = rememberMe;
    }
}