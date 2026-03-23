package com.um.springbootprojstructure.dto;

import com.um.springbootprojstructure.entity.Role;

import java.util.Set;

public class UserRoleAssignmentResponse {

    private Long userId;
    private String publicRef;
    private Set<Role> roles;

    public UserRoleAssignmentResponse() {}

    public UserRoleAssignmentResponse(Long userId, String publicRef, Set<Role> roles) {
        this.userId = userId;
        this.publicRef = publicRef;
        this.roles = roles;
    }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public String getPublicRef() { return publicRef; }
    public void setPublicRef(String publicRef) { this.publicRef = publicRef; }

    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }
}
