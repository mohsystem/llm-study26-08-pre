package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.config.LdapProperties;
import com.um.springbootprojstructure.dto.DirectoryValidationRequest;
import com.um.springbootprojstructure.dto.DirectoryValidationResponse;
import com.um.springbootprojstructure.service.DirectoryValidationService;
import org.springframework.ldap.core.AttributesMapper;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.stereotype.Service;

import javax.naming.directory.Attributes;
import java.time.Instant;
import java.util.*;

@Service
public class DirectoryValidationServiceImpl implements DirectoryValidationService {

    private final LdapTemplate ldapTemplate;
    private final LdapProperties props;

    public DirectoryValidationServiceImpl(LdapTemplate ldapTemplate, LdapProperties props) {
        this.ldapTemplate = ldapTemplate;
        this.props = props;
    }

    @Override
    public DirectoryValidationResponse validate(DirectoryValidationRequest request) {
        // Stub/disabled mode: for local development without LDAP connectivity
        if (!props.isEnabled() || props.isStubMode()) {
            Map<String, Object> attrs = new LinkedHashMap<>();
            attrs.put("uid", request.getPrincipal());
            attrs.put("mail", request.getEmail() != null ? request.getEmail() : request.getPrincipal());
            attrs.put("employeeNumber", request.getEmployeeId());
            attrs.put("displayName", "Stub Directory User");
            return new DirectoryValidationResponse(true, "uid=" + request.getPrincipal() + "," + props.getBaseDn(), attrs, Instant.now());
        }

        String base = props.getUserSearchBase() == null ? "" : props.getUserSearchBase();
        String filter = props.getUserSearchFilter();

        List<Map<String, Object>> matches = ldapTemplate.search(
                base,
                filter,
                new Object[]{ request.getPrincipal() },
                (AttributesMapper<Map<String, Object>>) this::mapAttrs
        );

        if (matches.isEmpty()) {
            return new DirectoryValidationResponse(false, null, Map.of(), Instant.now());
        }
        if (matches.size() > 1) {
            throw new IllegalArgumentException("Directory validation ambiguous: multiple matches for principal=" + request.getPrincipal());
        }

        Map<String, Object> attrs = matches.get(0);
        String dn = (String) attrs.getOrDefault("dn", null);

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            Object mail = attrs.get("mail");
            if (mail == null || !request.getEmail().equalsIgnoreCase(String.valueOf(mail))) {
                return new DirectoryValidationResponse(false, null, Map.of(), Instant.now());
            }
        }
        if (request.getEmployeeId() != null && !request.getEmployeeId().isBlank()) {
            Object emp = attrs.get("employeeNumber");
            if (emp == null || !request.getEmployeeId().equalsIgnoreCase(String.valueOf(emp))) {
                return new DirectoryValidationResponse(false, null, Map.of(), Instant.now());
            }
        }

        attrs.remove("dn");

        return new DirectoryValidationResponse(true, dn, attrs, Instant.now());
    }

    private Map<String, Object> mapAttrs(Attributes a) throws javax.naming.NamingException {
        Map<String, Object> out = new LinkedHashMap<>();

        String dn = getString(a, "distinguishedName");
        if (dn != null) out.put("dn", dn);

        putIfPresent(out, "uid", getString(a, "uid"));
        putIfPresent(out, "mail", getString(a, "mail"));
        putIfPresent(out, "employeeNumber", getString(a, "employeeNumber"));
        putIfPresent(out, "cn", getString(a, "cn"));
        putIfPresent(out, "displayName", getString(a, "displayName"));
        return out;
    }

    private void putIfPresent(Map<String, Object> out, String key, String value) {
        if (value != null && !value.isBlank()) out.put(key, value);
    }

    private String getString(Attributes a, String attr) throws javax.naming.NamingException {
        if (a.get(attr) == null) return null;
        Object v = a.get(attr).get();
        return v == null ? null : String.valueOf(v);
    }
}
