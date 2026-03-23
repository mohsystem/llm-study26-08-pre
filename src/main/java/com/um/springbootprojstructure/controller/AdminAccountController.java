package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.PasswordRulesRequest;
import com.um.springbootprojstructure.dto.PasswordRulesResponse;
import com.um.springbootprojstructure.service.PasswordRulesService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/accounts")
public class AdminAccountController {

    private final PasswordRulesService passwordRulesService;

    public AdminAccountController(PasswordRulesService passwordRulesService) {
        this.passwordRulesService = passwordRulesService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/password-rules")
    public ResponseEntity<PasswordRulesResponse> getPasswordRules() {
        return ResponseEntity.ok(passwordRulesService.getActiveRules());
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/password-rules")
    public ResponseEntity<PasswordRulesResponse> updatePasswordRules(@Valid @RequestBody PasswordRulesRequest request) {
        return ResponseEntity.ok(passwordRulesService.updateRules(request));
    }
}
