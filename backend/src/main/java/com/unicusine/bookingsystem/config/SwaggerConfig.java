package com.unicusine.bookingsystem.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI(){
        return new OpenAPI()
                    .info(new Info()
                            .title("Restaurent Table Booking API")
                            .version("1.0.0")
                            .description("Rest API for Restaurent Booking System")
                            .contact(new Contact()
                                        .name("Vedant Dhoble")
                                        .email("vedantdhoble04@gmail.com")
                                        .url("https://github.com/VedantDhoble"))
                            .license(new License()
                                        .name("MIT License")
                                        .url("https://opensource.org/licenses/MIT")))
                    .servers(List.of(
                        new Server().url("http://localhost:8081").description("Development Server")
                    ));
    }
}
