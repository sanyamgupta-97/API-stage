package com.theassay.wealthmax.advisorapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

        @Bean
        public OpenAPI customOpenAPI() {
                return new OpenAPI()
                                .info(new Info()
                                                .title("stagemyzone API")
                                                .description("This is the API documentation for the stagemyzone project developed by Wealthmax IT Team")
                                                .version("1.0")
                                                .contact(new Contact()
                                                                .name("Wealthmax Financial Advisers")
                                                                .email("stagemyzone@wealthmax.co.uk")
                                                                .url("https://stagemyzone.wealthmax.co.uk//")));
                                // .addSecurityItem(new SecurityRequirement().addList("bearerAuth"))
                                // .components(new Components()
                                //                 .addSecuritySchemes("bearerAuth", new SecurityScheme()
                                //                                 .type(SecurityScheme.Type.HTTP)
                                //                                 .scheme("bearer")
                                //                                 .bearerFormat("JWT")
                                //                                 .in(SecurityScheme.In.HEADER)
                                //                                 .name("Authorization")));
        }
}
