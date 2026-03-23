package com.um.springbootprojstructure.service.impl;

import com.um.springbootprojstructure.dto.PasswordRulesRequest;
import com.um.springbootprojstructure.dto.PasswordRulesResponse;
import com.um.springbootprojstructure.entity.PasswordRules;
import com.um.springbootprojstructure.mapper.PasswordRulesMapper;
import com.um.springbootprojstructure.repository.PasswordRulesRepository;
import com.um.springbootprojstructure.service.PasswordRulesService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class PasswordRulesServiceImpl implements PasswordRulesService {

    private static final Long ACTIVE_ID = 1L;

    private final PasswordRulesRepository repo;

    public PasswordRulesServiceImpl(PasswordRulesRepository repo) {
        this.repo = repo;
    }

    @Override
    public PasswordRulesResponse getActiveRules() {
        PasswordRules rules = repo.findById(ACTIVE_ID).orElseGet(() -> repo.save(new PasswordRules()));
        return PasswordRulesMapper.toResponse(rules);
    }

    @Override
    public PasswordRulesResponse updateRules(PasswordRulesRequest request) {
        PasswordRules rules = repo.findById(ACTIVE_ID).orElseGet(() -> {
            PasswordRules r = new PasswordRules();
            r.setId(ACTIVE_ID);
            return r;
        });

        PasswordRulesMapper.apply(rules, request);

        PasswordRules saved = repo.save(rules);
        return PasswordRulesMapper.toResponse(saved);
    }
}
