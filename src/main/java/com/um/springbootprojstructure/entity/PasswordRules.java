package com.um.springbootprojstructure.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "password_rules")
public class PasswordRules {

    @Id
    private Long id = 1L; // single-row table pattern

    @Column(nullable = false)
    private int minLength = 8;

    @Column(nullable = false)
    private boolean requireUppercase = true;

    @Column(nullable = false)
    private boolean requireLowercase = true;

    @Column(nullable = false)
    private boolean requireDigit = true;

    @Column(nullable = false)
    private boolean requireSpecial = false;

    @Column(nullable = false, length = 200)
    private String specialChars = "!@#$%^&*()-_=+[]{};:,.?/";

    @Column(nullable = false)
    private boolean disallowEmailAsPassword = true;

    @Column(nullable = false)
    private Instant updatedAt;

    @PrePersist
    @PreUpdate
    void touch() {
        this.updatedAt = Instant.now();
    }

    public PasswordRules() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
