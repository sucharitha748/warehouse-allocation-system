package com.warehouse.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI warehouseAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("Warehouse Allocation System API")

                        .description("Enterprise Warehouse Allocation System using Spring Boot")

                        .version("1.0")

                        .contact(new Contact()
                                .name("Sucharitha")
                                .email("sucharitha@example.com"))

                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0")))

                .externalDocs(new ExternalDocumentation()

                        .description("GitHub Repository")

                        .url("https://github.com/your-github-link"));

    }

}