package com.um.springbootprojstructure.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PasswordRulesRequest {

    @NotNull
    @Min(6)
    @Max(128)
    private Integer minLength;

    @NotNull
    private Boolean requireUppercase;

    @NotNull
    private Boolean requireLowercase;

    @NotNull
    private Boolean requireDigit;

    @NotNull
    private Boolean requireSpecial;

    @NotNull
    @Size(min = 1, max = 200)
    private String specialChars;

    @NotNull
    private Boolean disallowEmailAsPassword;

    public PasswordRulesRequest() {}

    public Integer getMinLength() { return minLength; }
    public void setMinLength(Integer minLength) { this.minLength = minLength; }

    public Boolean getRequireUppercase() { return requireUppercase; }
    public void setRequireUppercase(Boolean requireUppercase) { this.requireUppercase = requireUppercase; }

    public Boolean getRequireLowercase() { return requireLowercase; }
    public void setRequireLowercase(Boolean requireLowercase) { this.requireLowercase = requireLowercase; }

    public Boolean getRequireDigit() { return requireDigit; }
    public void setRequireDigit(Boolean requireDigit) { this.requireDigit = requireDigit; }

    public Boolean getRequireSpecial() { return requireSpecial; }
    public void setRequireSpecial(Boolean requireSpecial) { this.requireSpecial = requireSpecial; }

    public String getSpecialChars() { return specialChars; }
    public void setSpecialChars(String specialChars) { this.specialChars = specialChars; }

    public Boolean getDisallowEmailAsPassword() { return disallowEmailAsPassword; }
    public void setDisallowEmailAsPassword(Boolean disallowEmailAsPassword) { this.disallowEmailAsPassword = disallowEmailAsPassword; }
}
