package com.ecommerce.reliable.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {
    @Bean
    public OpenAPI customOpenApi(){
        SecurityScheme bearerScheme=new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .description("JWT Bearer Token");

        SecurityRequirement bearerRequirement=new SecurityRequirement()
                .addList("Bearer Authentication");

        return new OpenAPI()
                .info(new Info().title("Backend API Ecommerce")
                        .version("1.0")
                        .description("Backend application for ecommerce site")
                        .license(new License().name("Void"))
                        .contact(new Contact().name("ABHISHEK HR").email("abhishekhrabhishekhr8@gmail.com").url("https://github.com/Abhi00-1")))
                .externalDocs(new ExternalDocumentation().description("Other documentation for reference"))
                .components(new Components()
                .addSecuritySchemes("Bearer Authentication",bearerScheme)
        ).addSecurityItem(bearerRequirement);

    }
}
