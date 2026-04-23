package com.demoapp.server.config;

import javax.sql.DataSource;
import org.springframework.boot.autoconfigure.flyway.FlywayMigrationStrategy;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FlywayConfig {
    @Bean
    public FlywayMigrationStrategy flywayMigrationStrategy(DataSource dataSource, AppProperties properties) {
        return flyway -> {
            if (properties.getFlyway().isResetOnStartup() && isLocalDatabase(dataSource)) {
                try (var connection = dataSource.getConnection();
                     var statement = connection.createStatement()) {
                    statement.executeUpdate("DELETE FROM flyway_schema_history WHERE version IN ('1','2')");
                } catch (Exception ex) {
                    throw new IllegalStateException("Flyway history cleanup failed", ex);
                }
            }

            flyway.migrate();
        };
    }

    private boolean isLocalDatabase(DataSource dataSource) {
        try (var connection = dataSource.getConnection()) {
            String url = connection.getMetaData().getURL();
            return url.contains("localhost") || url.contains("127.0.0.1") || url.contains("host.docker.internal");
        } catch (Exception ex) {
            return false;
        }
    }
}