package com.polarbookshop.catalog_service.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jdbc.repository.config.EnableJdbcAuditing;

@Configuration
@EnableJdbcAuditing // Enables auditing for persistent entities
public class DataConfig {
}
