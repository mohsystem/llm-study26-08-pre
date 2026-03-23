package com.um.springbootprojstructure.dto;

import java.time.Instant;

public class LogoutResponse {
    private boolean success;
    private boolean revoked;
    private String message;
    private Instant timestamp;

    public LogoutResponse() {}

    public LogoutResponse(boolean success, boolean revoked, String message, Instant timestamp) {
        this.success = success;
        this.revoked = revoked;
        this.message = message;
        this.timestamp = timestamp;
    }

    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public boolean isRevoked() { return revoked; }
    public void setRevoked(boolean revoked) { this.revoked = revoked; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
