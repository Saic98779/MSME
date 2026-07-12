package com.metaverse.msme;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.data.mongo.MongoDataAutoConfiguration;
import org.springframework.boot.autoconfigure.mongo.MongoAutoConfiguration;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;

import java.util.concurrent.TimeUnit;

@SpringBootApplication(exclude = {MongoAutoConfiguration.class, MongoDataAutoConfiguration.class})
@EnableJpaAuditing
@ComponentScan(basePackages = "com.metaverse.msme")
@ConfigurationPropertiesScan
public class MsmeApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsmeApplication.class, args);
    }

    @Bean
    public ObjectMapper objectMapper() {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        return mapper;
    }

    @org.springframework.context.annotation.Configuration
    @ConditionalOnProperty(prefix = "app.mongo", name = "enabled", havingValue = "true")
    @EnableMongoRepositories(basePackages = "com.metaverse.msme.mongo.repository")
    static class MongoRepositoriesConfiguration {
    }

    @org.springframework.context.annotation.Configuration
    @ConditionalOnProperty(prefix = "app.mongo", name = "enabled", havingValue = "true")
    static class MongoTemplateConfiguration {

        @Bean
        @Lazy
        public MongoClient mongoClient(@Value("${spring.data.mongodb.uri}") String mongoUri) {
            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(mongoUri))
                    .applyToSocketSettings(builder -> builder.readTimeout(10, TimeUnit.SECONDS))
                    .applyToClusterSettings(builder -> builder.serverSelectionTimeout(5, TimeUnit.SECONDS))
                    .applyToConnectionPoolSettings(builder -> builder.maxWaitTime(5, TimeUnit.SECONDS))
                    .build();
            return MongoClients.create(settings);
        }

        @Bean
        @Lazy
        public MongoTemplate mongoTemplate(MongoClient mongoClient) {
            return new MongoTemplate(mongoClient, "msme-industry");
        }
    }
}
