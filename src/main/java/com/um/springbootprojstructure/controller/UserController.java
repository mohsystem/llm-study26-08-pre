package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.UserProfileResponse;
import com.um.springbootprojstructure.dto.UserProfileUpdateRequest;
import com.um.springbootprojstructure.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/{publicRef}")
    public ResponseEntity<UserProfileResponse> getUserProfile(@PathVariable String publicRef) {
        return ResponseEntity.ok(userService.getProfileByPublicRef(publicRef));
    }

    @PutMapping("/{publicRef}")
    public ResponseEntity<UserProfileResponse> updateUserProfile(
            @PathVariable String publicRef,
            @Valid @RequestBody UserProfileUpdateRequest request
    ) {
        return ResponseEntity.ok(userService.updateProfileByPublicRef(publicRef, request));
    }
}
