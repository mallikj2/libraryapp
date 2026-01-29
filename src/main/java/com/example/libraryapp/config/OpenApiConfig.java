package com.example.libraryapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI openApiCustomizer() {
        return new OpenAPI()
                .info(new Info()
                        .title("Library API")
                        .version("v1")
                        .description("REST API for Library App")
                        .contact(new Contact().name("Library Team").email("dev@example.com"))
                );
    }
}
