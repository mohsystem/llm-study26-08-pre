package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.XmlImportRecordResult;
import com.um.springbootprojstructure.dto.XmlImportSummaryResponse;
import com.um.springbootprojstructure.dto.legacy.LegacyUserXml;
import com.um.springbootprojstructure.dto.legacy.LegacyUsersXml;
import com.um.springbootprojstructure.entity.Role;
import com.um.springbootprojstructure.entity.User;
import com.um.springbootprojstructure.repository.UserRepository;
import com.um.springbootprojstructure.service.AdminUserImportService;
import jakarta.transaction.Transactional;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.Unmarshaller;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.xml.sax.InputSource;

import javax.xml.XMLConstants;
import javax.xml.parsers.SAXParserFactory;
import java.io.InputStream;
import java.time.Instant;
import java.util.*;

@Service
@Transactional
public class AdminUserImportServiceImpl implements AdminUserImportService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminUserImportServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public XmlImportSummaryResponse importLegacyUsersXml(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("XML file is required");
        }

        LegacyUsersXml legacy = parseXmlSecurely(file);

        List<XmlImportRecordResult> results = new ArrayList<>();
        int imported = 0, skipped = 0, rejected = 0;

        List<LegacyUserXml> records = legacy.getUsers() != null ? legacy.getUsers() : List.of();
        int index = 0;

        for (LegacyUserXml r : records) {
            index++;

            String email = safeTrim(r.getEmail());
            String name = safeTrim(r.getName());
            String publicRef = safeTrim(r.getPublicRef());

            // Basic validation
            if (email == null || email.isBlank()) {
                rejected++;
                results.add(new XmlImportRecordResult(index, null, publicRef, "REJECTED", "Missing email"));
                continue;
            }
            if (name == null || name.isBlank()) {
                rejected++;
                results.add(new XmlImportRecordResult(index, email, publicRef, "REJECTED", "Missing name"));
                continue;
            }

            // Skip duplicates by email
            if (userRepository.existsByEmail(email)) {
                skipped++;
                results.add(new XmlImportRecordResult(index, email, publicRef, "SKIPPED", "Email already exists"));
                continue;
            }

            // If legacy provides publicRef, ensure it doesn't collide
            if (publicRef != null && !publicRef.isBlank() && userRepository.existsByPublicRef(publicRef)) {
                rejected++;
                results.add(new XmlImportRecordResult(index, email, publicRef, "REJECTED", "publicRef already exists"));
                continue;
            }

            User u = new User();
            u.setName(name);
            u.setEmail(email);
            u.setActive(r.getActive() == null ? true : r.getActive());

            if (publicRef != null && !publicRef.isBlank()) {
                u.setPublicRef(publicRef);
            }

            // Roles
            Set<Role> roles = new HashSet<>();
            if (r.getRoles() != null) {
                for (String roleStr : r.getRoles()) {
                    if (roleStr == null || roleStr.isBlank()) continue;
                    try {
                        roles.add(Role.valueOf(roleStr.trim().toUpperCase(Locale.ROOT)));
                    } catch (IllegalArgumentException ex) {
                        rejected++;
                        results.add(new XmlImportRecordResult(index, email, publicRef, "REJECTED", "Unknown role: " + roleStr));
                        roles = null;
                        break;
                    }
                }
                if (roles == null) continue;
            }

            if (roles.isEmpty()) roles.add(Role.USER);
            u.setRoles(roles);

            String tempPassword = UUID.randomUUID().toString();
            u.setPasswordHash(passwordEncoder.encode(tempPassword));

            userRepository.save(u);
            imported++;
            results.add(new XmlImportRecordResult(index, email, u.getPublicRef(), "IMPORTED", "Created"));
        }

        return new XmlImportSummaryResponse(
                records.size(),
                imported,
                skipped,
                rejected,
                Instant.now(),
                results
        );
    }

    private LegacyUsersXml parseXmlSecurely(MultipartFile file) {
        try (InputStream is = file.getInputStream()) {
            JAXBContext ctx = JAXBContext.newInstance(LegacyUsersXml.class);

            SAXParserFactory spf = SAXParserFactory.newInstance();
            spf.setNamespaceAware(true);
            spf.setFeature(XMLConstants.FEATURE_SECURE_PROCESSING, true);
            spf.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            spf.setFeature("http://xml.org/sax/features/external-general-entities", false);
            spf.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            spf.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);

            var xmlReader = spf.newSAXParser().getXMLReader();
            InputSource inputSource = new InputSource(is);

            Unmarshaller unmarshaller = ctx.createUnmarshaller();
            var saxSource = new javax.xml.transform.sax.SAXSource(xmlReader, inputSource);

            Object obj = unmarshaller.unmarshal(saxSource);
            return (LegacyUsersXml) obj;
        } catch (Exception e) {
            throw new IllegalArgumentException("Failed to parse XML: " + e.getMessage(), e);
        }
    }

    private String safeTrim(String s) {
        return s == null ? null : s.trim();
    }
}
