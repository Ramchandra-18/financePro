package com.financepro.financepro.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.*;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI financeProOpenAPI() {

        return new OpenAPI()
                .info(
                        new Info()
                                .title("FinancePro API")
                                .version("1.0")
                                .description(
                                        "Finance Management System APIs")
                                .contact(
                                        new Contact()
                                                .name("Ramchandra")
                                                .email("ram@gmail.com")));
    }
}