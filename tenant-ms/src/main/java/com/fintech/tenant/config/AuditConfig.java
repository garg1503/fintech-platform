package com.fintech.tenant.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@Configuration
@EnableJpaAuditing // This tells spring to automatically track timestamps
public class AuditConfig {

}
