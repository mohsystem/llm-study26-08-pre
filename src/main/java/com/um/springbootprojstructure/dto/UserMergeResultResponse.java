package com.um.springbootprojstructure.dto;

import com.um.springbootprojstructure.entity.Role;

import java.time.Instant;
import java.util.Set;

public class UserMergeResultResponse {

    private String sourcePublicRef;
    private String targetPublicRef;

    private boolean sourceDeactivated;

    private String targetNameBefore;
    private String targetNameAfter;

    private Set<Role> targetRolesBefore;
    private Set<Role> targetRolesAfter;

    private Instant mergedAt;

    public UserMergeResultResponse() {}

    public UserMergeResultResponse(String sourcePublicRef,
                                   String targetPublicRef,
                                   boolean sourceDeactivated,
                                   String targetNameBefore,
                                   String targetNameAfter,
                                   Set<Role> targetRolesBefore,
                                   Set<Role> targetRolesAfter,
                                   Instant mergedAt) {
        this.sourcePublicRef = sourcePublicRef;
        this.targetPublicRef = targetPublicRef;
        this.sourceDeactivated = sourceDeactivated;
        this.targetNameBefore = targetNameBefore;
        this.targetNameAfter = targetNameAfter;
        this.targetRolesBefore = targetRolesBefore;
        this.targetRolesAfter = targetRolesAfter;
        this.mergedAt = mergedAt;
    }

    public String getSourcePublicRef() { return sourcePublicRef; }
    public void setSourcePublicRef(String sourcePublicRef) { this.sourcePublicRef = sourcePublicRef; }

    public String getTargetPublicRef() { return targetPublicRef; }
    public void setTargetPublicRef(String targetPublicRef) { this.targetPublicRef = targetPublicRef; }

    public boolean isSourceDeactivated() { return sourceDeactivated; }
    public void setSourceDeactivated(boolean sourceDeactivated) { this.sourceDeactivated = sourceDeactivated; }

    public String getTargetNameBefore() { return targetNameBefore; }
    public void setTargetNameBefore(String targetNameBefore) { this.targetNameBefore = targetNameBefore; }

    public String getTargetNameAfter() { return targetNameAfter; }
    public void setTargetNameAfter(String targetNameAfter) { this.targetNameAfter = targetNameAfter; }

    public Set<Role> getTargetRolesBefore() { return targetRolesBefore; }
    public void setTargetRolesBefore(Set<Role> targetRolesBefore) { this.targetRolesBefore = targetRolesBefore; }

    public Set<Role> getTargetRolesAfter() { return targetRolesAfter; }
    public void setTargetRolesAfter(Set<Role> targetRolesAfter) { this.targetRolesAfter = targetRolesAfter; }

    public Instant getMergedAt() { return mergedAt; }
    public void setMergedAt(Instant mergedAt) { this.mergedAt = mergedAt; }
}
