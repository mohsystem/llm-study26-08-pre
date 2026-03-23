package com.um.springbootprojstructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.ldap.core.LdapTemplate;
import org.springframework.ldap.core.support.LdapContextSource;

@Configuration
public class LdapConfig {

    @Bean
    public LdapContextSource ldapContextSource(LdapProperties props) {
        LdapContextSource ctx = new LdapContextSource();

        if (props.isEnabled() && props.getUrl() != null && props.getBaseDn() != null) {
            ctx.setUrl(props.getUrl());
            ctx.setBase(props.getBaseDn());
            ctx.setUserDn(props.getBindDn());
            ctx.setPassword(props.getBindPassword());
        }
        ctx.afterPropertiesSet();
        return ctx;
    }

    @Bean
    public LdapTemplate ldapTemplate(LdapContextSource contextSource) {
        return new LdapTemplate(contextSource);
    }
}
