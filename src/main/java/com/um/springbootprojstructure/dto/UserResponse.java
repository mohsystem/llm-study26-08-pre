package com.um.springbootprojstructure.dto;

import com.um.springbootprojstructure.entity.Role;
import java.time.Instant;
import java.util.Set;

public class UserResponse {
    private Long id;
    private String publicRef;    // Added publicRef
    private String name;
    private String email;
    private boolean active;
    private Set<Role> roles;
    private Instant createdAt;
    private Instant updatedAt;

    public UserResponse() {}

    public UserResponse(Long id, String publicRef, String name, String email, boolean active, Set<Role> roles, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.publicRef = publicRef;
        this.name = name;
        this.email = email;
        this.active = active;
        this.roles = roles;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPublicRef() { return publicRef; }
    public void setPublicRef(String publicRef) { this.publicRef = publicRef; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
