package com.example.multi_datasource.activity.datasource;


import com.zaxxer.hikari.HikariDataSource;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.autoconfigure.DataSourceProperties;
import org.springframework.boot.jpa.EntityManagerFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.transaction.PlatformTransactionManager;

@Configuration
@EnableJpaRepositories(
        entityManagerFactoryRef = "activityEntityManagerFactory",
        transactionManagerRef = "activityTransactionManager",
        basePackages = {"com.example.multi_datasource.activity.repository"}
)
public class ActivitiyDatasourceConfig {

    @Bean
    @ConfigurationProperties("spring.datasource.activity")
    public DataSourceProperties activityDatasourceProperties() {
        return new DataSourceProperties();
    }

    @Bean
    @ConfigurationProperties(prefix = "spring.datasource.activity.hikari")
    public HikariDataSource activityDataSource() {
        return (HikariDataSource) activityDatasourceProperties().initializeDataSourceBuilder().build();
    }

    @Bean(name = "activityEntityManagerFactory")
    @ConfigurationProperties(prefix = "spring.datasource.activity")
    public LocalContainerEntityManagerFactoryBean activityEntityManagerFactory(
            EntityManagerFactoryBuilder builder
    ) {
        return builder
                .dataSource(activityDataSource())
                .packages("com.example.multi_datasource.activity.entity")
                .persistenceUnit("activity_db")
                .build();

    }

    @Bean(name = "activityTransactionManager")
    @ConfigurationProperties(prefix = "spring.datasource.activity")
    public PlatformTransactionManager activityTransactionManager(
            @Qualifier("activityEntityManagerFactory") EntityManagerFactory entityManagerFactory) {
        return new JpaTransactionManager(entityManagerFactory);
    }
}
