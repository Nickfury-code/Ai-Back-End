package com.faraz.SpringAIChatBot.dto;

public class LoginRequest {
    private String method; // "email" or "phone"
    private String value; // email address or phone number
    private DeviceInfo deviceInfo; // optional device information

    public LoginRequest() {}

    public LoginRequest(String method, String value, DeviceInfo deviceInfo) {
        this.method = method;
        this.value = value;
        this.deviceInfo = deviceInfo;
    }

    // Getters and Setters
    public String getMethod() {
        return method;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public DeviceInfo getDeviceInfo() {
        return deviceInfo;
    }

    public void setDeviceInfo(DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public static class DeviceInfo {
        private String userAgent;
        private String ipAddress;

        public DeviceInfo() {}

        public DeviceInfo(String userAgent, String ipAddress) {
            this.userAgent = userAgent;
            this.ipAddress = ipAddress;
        }

        // Getters and Setters
        public String getUserAgent() {
            return userAgent;
        }

        public void setUserAgent(String userAgent) {
            this.userAgent = userAgent;
        }

        public String getIpAddress() {
            return ipAddress;
        }

        public void setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
        }
    }
}