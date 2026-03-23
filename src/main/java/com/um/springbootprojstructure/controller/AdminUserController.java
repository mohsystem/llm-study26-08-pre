package com.um.springbootprojstructure.controller;

import com.um.springbootprojstructure.dto.*;
import com.um.springbootprojstructure.service.AdminUserImportService;
import com.um.springbootprojstructure.service.AdminUserService;
import com.um.springbootprojstructure.service.DirectoryValidationService;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final AdminUserService adminUserService;
    private final AdminUserImportService adminUserImportService;
    private final DirectoryValidationService directoryValidationService;

    public AdminUserController(AdminUserService adminUserService,
                               AdminUserImportService adminUserImportService,
                               DirectoryValidationService directoryValidationService) {
        this.adminUserService = adminUserService;
        this.adminUserImportService = adminUserImportService;
        this.directoryValidationService = directoryValidationService;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/merge")
    public ResponseEntity<UserMergeResultResponse> merge(@Valid @RequestBody UserMergeRequest request) {
        return ResponseEntity.ok(adminUserService.mergeUsers(request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/role")
    public ResponseEntity<UserRoleAssignmentResponse> updateRole(
            @PathVariable Long id,
            @Valid @RequestBody UpdateUserRolesRequest request
    ) {
        return ResponseEntity.ok(adminUserService.updateUserRoles(id, request));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(value = "/import-xml", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<XmlImportSummaryResponse> importXml(@RequestPart("file") MultipartFile file) {
        return ResponseEntity.ok(adminUserImportService.importLegacyUsersXml(file));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/validate-directory")
    public ResponseEntity<DirectoryValidationResponse> validateDirectory(
            @Valid @RequestBody DirectoryValidationRequest request
    ) {
        return ResponseEntity.ok(directoryValidationService.validate(request));
    }
}
