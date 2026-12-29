package com.luisbaquiax.estudianteasignacion.auth.infrastructure.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(InitialUsersProperties.class)
class AuthConfig {
}
