package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.UpdateUserRolesRequest;
import com.um.springbootprojstructure.dto.UserMergeRequest;
import com.um.springbootprojstructure.dto.UserMergeResultResponse;
import com.um.springbootprojstructure.dto.UserRoleAssignmentResponse;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.AdminUserService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Service
@Transactional
public class AdminUserServiceImpl implements AdminUserService {

    private final UserRepository userRepository;

    public AdminUserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserMergeResultResponse mergeUsers(UserMergeRequest request) {
        if (request.getSourcePublicRef().equals(request.getTargetPublicRef())) {
            throw new IllegalArgumentException("sourcePublicRef and targetPublicRef must be different");
        }

        User source = userRepository.findByPublicRef(request.getSourcePublicRef())
                .orElseThrow(() -> new IllegalArgumentException("User not found (sourcePublicRef): " + request.getSourcePublicRef()));

        User target = userRepository.findByPublicRef(request.getTargetPublicRef())
                .orElseThrow(() -> new IllegalArgumentException("User not found (targetPublicRef): " + request.getTargetPublicRef()));

        String targetNameBefore = target.getName();
        Set<Role> rolesBefore = new HashSet<>(target.getRoles());

        // Consolidate name: if target name blank, use source name; else keep target
        if (target.getName() == null || target.getName().isBlank()) {
            target.setName(source.getName());
        }

        // Consolidate roles: union of both
        Set<Role> unionRoles = new HashSet<>();
        if (target.getRoles() != null) unionRoles.addAll(target.getRoles());
        if (source.getRoles() != null) unionRoles.addAll(source.getRoles());
        target.setRoles(unionRoles);

        // Consolidate active: keep target active; deactivate source
        boolean sourceWasActive = source.isActive();
        source.setActive(false);

        // NOTE: If you later have related tables, re-point those foreign keys from source -> target here.

        userRepository.save(target);
        userRepository.save(source);

        return new UserMergeResultResponse(
                source.getPublicRef(),
                target.getPublicRef(),
                sourceWasActive, // true if it was active and we deactivated it
                targetNameBefore,
                target.getName(),
                rolesBefore,
                target.getRoles(),
                Instant.now()
        );
    }

    @Override
    public UserRoleAssignmentResponse updateUserRoles(Long userId, UpdateUserRolesRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        if (request.getRoles() == null || request.getRoles().isEmpty()) {
            throw new IllegalArgumentException("roles must not be empty");
        }

        // Safety rule: always keep at least USER role (optional but recommended)
        if (!request.getRoles().contains(Role.USER)) {
            throw new IllegalArgumentException("roles must include USER");
        }

        user.setRoles(new HashSet<>(request.getRoles()));
        User saved = userRepository.save(user);

        return new UserRoleAssignmentResponse(saved.getId(), saved.getPublicRef(), saved.getRoles());
    }
}
