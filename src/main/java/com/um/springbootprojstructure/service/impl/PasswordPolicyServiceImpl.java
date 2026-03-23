package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.entity.PasswordRules;
import com.um.springbootprojstructure.repository.PasswordRulesRepository;
import com.um.springbootprojstructure.service.PasswordPolicyService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class PasswordPolicyServiceImpl implements PasswordPolicyService {

    private static final Long ACTIVE_ID = 1L;

    private final PasswordRulesRepository repo;

    public PasswordPolicyServiceImpl(PasswordRulesRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<String> validate(String rawPassword, String emailOrUsernameNullable) {
        PasswordRules r = getRulesEntity();
        List<String> errors = new ArrayList<>();

        if (rawPassword == null) {
            errors.add("Password is required");
            return errors;
        }
        if (rawPassword.length() < r.getMinLength()) {
            errors.add("Password must be at least " + r.getMinLength() + " characters");
        }
        if (r.isRequireUppercase() && rawPassword.chars().noneMatch(Character::isUpperCase)) {
            errors.add("Password must contain an uppercase letter");
        }
        if (r.isRequireLowercase() && rawPassword.chars().noneMatch(Character::isLowerCase)) {
            errors.add("Password must contain a lowercase letter");
        }
        if (r.isRequireDigit() && rawPassword.chars().noneMatch(Character::isDigit)) {
            errors.add("Password must contain a digit");
        }
        if (r.isRequireSpecial()) {
            String specials = r.getSpecialChars() == null ? "" : r.getSpecialChars();
            boolean hasSpecial = rawPassword.chars().anyMatch(c -> specials.indexOf(c) >= 0);
            if (!hasSpecial) {
                errors.add("Password must contain a special character from: " + specials);
            }
        }
        if (r.isDisallowEmailAsPassword()
                && emailOrUsernameNullable != null
                && !emailOrUsernameNullable.isBlank()
                && rawPassword.equalsIgnoreCase(emailOrUsernameNullable.trim())) {
            errors.add("Password must not equal the email/username");
        }

        return errors;
    }

    @Override
    public PasswordRules getRulesEntity() {
        return repo.findById(ACTIVE_ID).orElseGet(() -> repo.save(new PasswordRules()));
    }
}
