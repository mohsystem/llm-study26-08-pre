package com.um.springbootprojstructure.mapper;

import com.um.springbootprojstructure.dto.UserCreateRequest;
import com.um.springbootprojstructure.dto.UserResponse;
import com.um.springbootprojstructure.dto.UserUpdateRequest;
import com.um.springbootprojstructure.dto.UserProfileResponse;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;

import java.util.Set;

public final class UserMapper {

    private UserMapper() {}

    public static User toEntity(UserCreateRequest req, String passwordHash) {
        User u = new User();
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setPasswordHash(passwordHash);
        u.setActive(true);
        u.setRoles(Set.of(Role.USER)); // default
        return u;
    }

    public static void updateEntity(User u, UserUpdateRequest req) {
        u.setName(req.getName());
        u.setEmail(req.getEmail());
        u.setActive(req.isActive());
    }

    public static UserResponse toResponse(User u) {
        return new UserResponse(
                u.getId(),
                u.getPublicRef(),
                u.getName(),
                u.getEmail(),
                u.isActive(),
                u.getRoles(),
                u.getCreatedAt(),
                u.getUpdatedAt()
        );
    }

    public static UserProfileResponse toProfileResponse(User u) {
        return new UserProfileResponse(
                u.getPublicRef(),
                u.getName(),
                u.isActive(),
                u.getCreatedAt(),
                u.getUpdatedAt()
        );
    }
}
