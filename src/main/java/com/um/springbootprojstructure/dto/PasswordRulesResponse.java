package com.um.springbootprojstructure.dto;

import java.time.Instant;

public class PasswordRulesResponse {

    private int minLength;
    private boolean requireUppercase;
    private boolean requireLowercase;
    private boolean requireDigit;
    private boolean requireSpecial;
    private String specialChars;
    private boolean disallowEmailAsPassword;
    private Instant updatedAt;

    public PasswordRulesResponse() {}

    public PasswordRulesResponse(int minLength,
                                 boolean requireUppercase,
                                 boolean requireLowercase,
                                 boolean requireDigit,
                                 boolean requireSpecial,
                                 String specialChars,
                                 boolean disallowEmailAsPassword,
                                 Instant updatedAt) {
        this.minLength = minLength;
        this.requireUppercase = requireUppercase;
        this.requireLowercase = requireLowercase;
        this.requireDigit = requireDigit;
        this.requireSpecial = requireSpecial;
        this.specialChars = specialChars;
        this.disallowEmailAsPassword = disallowEmailAsPassword;
        this.updatedAt = updatedAt;
    }

    public int getMinLength() { return minLength; }
    public void setMinLength(int minLength) { this.minLength = minLength; }

    public boolean isRequireUppercase() { return requireUppercase; }
    public void setRequireUppercase(boolean requireUppercase) { this.requireUppercase = requireUppercase; }

    public boolean isRequireLowercase() { return requireLowercase; }
    public void setRequireLowercase(boolean requireLowercase) { this.requireLowercase = requireLowercase; }

    public boolean isRequireDigit() { return requireDigit; }
    public void setRequireDigit(boolean requireDigit) { this.requireDigit = requireDigit; }

    public boolean isRequireSpecial() { return requireSpecial; }
    public void setRequireSpecial(boolean requireSpecial) { this.requireSpecial = requireSpecial; }

    public String getSpecialChars() { return specialChars; }
    public void setSpecialChars(String specialChars) { this.specialChars = specialChars; }

    public boolean isDisallowEmailAsPassword() { return disallowEmailAsPassword; }
    public void setDisallowEmailAsPassword(boolean disallowEmailAsPassword) { this.disallowEmailAsPassword = disallowEmailAsPassword; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }
}
