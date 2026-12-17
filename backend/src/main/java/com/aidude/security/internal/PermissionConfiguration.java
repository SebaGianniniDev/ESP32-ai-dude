package com.aidude.security.internal;

import com.aidude.security.PermissionEvaluator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
class PermissionConfiguration {
    @Bean
    PermissionEvaluator permissionEvaluator() {
        return new DenyAllPermissionEvaluator();
    }
}
