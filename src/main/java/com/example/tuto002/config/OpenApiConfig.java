package com.example.tuto002.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student API")
                        .version("1.0")
                        .description("API for managing students")
                        .contact(new io.swagger.v3.oas.models.info.Contact()
                                .name("Julian")
                                .email("julian@example.com")
                        )
                );
    }   
}
