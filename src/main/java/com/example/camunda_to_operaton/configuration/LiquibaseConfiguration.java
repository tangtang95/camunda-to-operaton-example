package com.example.camunda_to_operaton.configuration;

import liquibase.integration.spring.SpringLiquibase;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@ConditionalOnProperty( value = "spring.liquibase.enabled", havingValue = "true")
public class LiquibaseConfiguration {

    private static final String CAMUNDA_CHANGELOG ="classpath:org/camunda/bpm/engine/db/liquibase/camunda-changelog.xml";

    @Bean
    public SpringLiquibase liquibaseUpdateChangelog(DataSource dataSource) {
        SpringLiquibase liquibase = new SpringLiquibase();
        liquibase.setDataSource(dataSource);
        liquibase.setChangeLog(CAMUNDA_CHANGELOG);

        return liquibase;
    }
}
