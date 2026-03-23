package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.entity.PasswordRules;

import java.util.List;

public interface PasswordPolicyService {
    List<String> validate(String rawPassword, String emailOrUsernameNullable);
    PasswordRules getRulesEntity(); // for internal use if needed
}
