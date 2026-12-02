package org.zadints.zadintsapi.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DataSourceConfig {

    @Bean
    public DataSource dataSource(
            @Value("${spring.datasource.url}") String url) {

        HikariDataSource ds = new HikariDataSource();

        ds.setJdbcUrl(url);
        ds.setConnectionInitSql(
                "PRAGMA foreign_keys = ON; " +
                "PRAGMA journal_mode = WAL; " +
                "PRAGMA synchronous = NORMAL; " +
                "PRAGMA busy_timeout = 5000;"
        );
        ds.setMaximumPoolSize(10);

        return ds;
    }
}
