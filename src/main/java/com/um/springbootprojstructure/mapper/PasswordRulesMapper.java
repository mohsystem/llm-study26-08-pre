package com.um.springbootprojstructure.mapper;

import com.um.springbootprojstructure.dto.PasswordRulesRequest;
import com.um.springbootprojstructure.dto.PasswordRulesResponse;
import com.um.springbootprojstructure.entity.PasswordRules;

public final class PasswordRulesMapper {

    private PasswordRulesMapper() {}

    public static PasswordRulesResponse toResponse(PasswordRules e) {
        return new PasswordRulesResponse(
                e.getMinLength(),
                e.isRequireUppercase(),
                e.isRequireLowercase(),
                e.isRequireDigit(),
                e.isRequireSpecial(),
                e.getSpecialChars(),
                e.isDisallowEmailAsPassword(),
                e.getUpdatedAt()
        );
    }

    public static void apply(PasswordRules e, PasswordRulesRequest r) {
        e.setMinLength(r.getMinLength());
        e.setRequireUppercase(r.getRequireUppercase());
        e.setRequireLowercase(r.getRequireLowercase());
        e.setRequireDigit(r.getRequireDigit());
        e.setRequireSpecial(r.getRequireSpecial());
        e.setSpecialChars(r.getSpecialChars());
        e.setDisallowEmailAsPassword(r.getDisallowEmailAsPassword());
    }
}
