package com.um.springbootprojstructure.service;

import com.um.springbootprojstructure.dto.UpdateUserRolesRequest;
import com.um.springbootprojstructure.dto.UserMergeRequest;
import com.um.springbootprojstructure.dto.UserMergeResultResponse;
import com.um.springbootprojstructure.dto.UserRoleAssignmentResponse;

public interface AdminUserService {
    UserMergeResultResponse mergeUsers(UserMergeRequest request);
    UserRoleAssignmentResponse updateUserRoles(Long userId, UpdateUserRolesRequest request);
}
