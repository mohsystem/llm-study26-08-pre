package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Identity attributes required for directory validation.
 * "principal" can be uid/username OR email OR employee id depending on filter.
 */
public class DirectoryValidationRequest {

    @NotBlank
    @Size(max = 256)
    private String principal;

    // optional hints if you want to tighten matching later
    @Size(max = 256)
    private String email;

    @Size(max = 256)
    private String employeeId;

    public DirectoryValidationRequest() {}

    public DirectoryValidationRequest(String principal, String email, String employeeId) {
        this.principal = principal;
        this.email = email;
        this.employeeId = employeeId;
    }

    public String getPrincipal() { return principal; }
    public void setPrincipal(String principal) { this.principal = principal; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }
}
