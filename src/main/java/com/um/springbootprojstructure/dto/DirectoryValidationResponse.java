package com.um.springbootprojstructure.dto;

import java.time.Instant;
import java.util.Map;

public class DirectoryValidationResponse {

    private boolean matched;
    private String dn; // distinguished name if matched
    private Map<String, Object> attributes; // returned subset of LDAP attributes
    private Instant timestamp;

    public DirectoryValidationResponse() {}

    public DirectoryValidationResponse(boolean matched, String dn, Map<String, Object> attributes, Instant timestamp) {
        this.matched = matched;
        this.dn = dn;
        this.attributes = attributes;
        this.timestamp = timestamp;
    }

    public boolean isMatched() { return matched; }
    public void setMatched(boolean matched) { this.matched = matched; }

    public String getDn() { return dn; }
    public void setDn(String dn) { this.dn = dn; }

    public Map<String, Object> getAttributes() { return attributes; }
    public void setAttributes(Map<String, Object> attributes) { this.attributes = attributes; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }
}
