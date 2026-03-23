package com.um.springbootprojstructure.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties({
        PromptHistoryProperties.class,
        AdminSeedProperties.class,
        JwtProperties.class,
        LdapProperties.class
})
public class AppConfig {
}
