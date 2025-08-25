package com.example.camunda_to_operaton.configuration;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@ConditionalOnProperty( value = "spring.liquibase.enabled", havingValue = "true")
public class LiquibaseConfiguration {

    private static final String OPERATON_CHANGELOG ="classpath:org/operaton/bpm/engine/db/liquibase/operaton-changelog.xml";

    @Bean
    public SpringLiquibase liquibaseUpdateChangelog(DataSource dataSource) {
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setChangeLog(OPERATON_CHANGELOG);

        return liquibase;
    }
}
