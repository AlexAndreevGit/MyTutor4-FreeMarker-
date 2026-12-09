package com.MyTutor2.dataInitialisation;

import liquibase.exception.LiquibaseException;
import liquibase.integration.spring.SpringLiquibase;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;

// Runs after startup, so Hibernate has already created the tables.
@Component
@Order(1)
public class LiquibaseDataRunner implements ApplicationRunner {

    private final DataSource dataSource;
    private final ResourceLoader resourceLoader;
    private final String changeLog;
    private final String contexts;

    public LiquibaseDataRunner(DataSource dataSource,
                               ResourceLoader resourceLoader,
                               @Value("${app.liquibase.change-log}") String changeLog,
                               @Value("${app.liquibase.contexts}") String contexts) {
        this.dataSource = dataSource;
        this.resourceLoader = resourceLoader;
        this.changeLog = changeLog;
        this.contexts = contexts;
    }

    @Override
    public void run(ApplicationArguments args) throws LiquibaseException {
        SpringLiquibase liquibase = new SpringLiquibase(); // deliberately not a bean
        liquibase.setDataSource(dataSource);
        liquibase.setResourceLoader(resourceLoader);
        liquibase.setChangeLog(changeLog);
        liquibase.setContexts(contexts);
        liquibase.afterPropertiesSet(); // runs the migration
    }
}