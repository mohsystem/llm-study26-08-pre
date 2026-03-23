package com.um.springbootprojstructure.dto;

import java.time.Instant;

public class UserProfileResponse {
    private String publicRef;
    private String name;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;

    public UserProfileResponse() {}

    public UserProfileResponse(String publicRef, String name, boolean active, Instant createdAt, Instant updatedAt) {
        this.publicRef = publicRef;
        this.name = name;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getPublicRef() { return publicRef; }
    public void setPublicRef(String publicRef) { this.publicRef = publicRef; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
