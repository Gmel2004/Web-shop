package com.webshop.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI webShopOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Web Shop API")
                        .description("Web Shop REST API")
                        .version("1.0"));
    }
}
