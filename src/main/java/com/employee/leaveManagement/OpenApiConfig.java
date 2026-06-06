package com.employee.leaveManagement;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("My Spring Boot 4 API")
                        .version("v1.0.0")
                        .description("This is the API documentation for my Spring Boot 4.0.3 project.")
                        .license(new License().name("Apache 2.0").url("https://springdoc.org")));
    }
}