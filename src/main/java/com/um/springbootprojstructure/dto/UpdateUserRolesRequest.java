package com.um.springbootprojstructure.dto;

import com.um.springbootprojstructure.entity.Role;
import jakarta.validation.constraints.NotEmpty;

import java.util.Set;

public class UpdateUserRolesRequest {

    @NotEmpty
    private Set<Role> roles;

    public UpdateUserRolesRequest() {}

    public UpdateUserRolesRequest(Set<Role> roles) {
        this.roles = roles;
    }

    public Set<Role> getRoles() { return roles; }
    public void setRoles(Set<Role> roles) { this.roles = roles; }
}
