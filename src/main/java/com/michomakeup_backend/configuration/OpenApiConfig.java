package com.michomakeup_backend.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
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
                        .title("API - MichoMakeup")
                        .version("1.0.0")
                        .description(getFormattedDescription())
                        .termsOfService("https://github.com/https-michi")
                        .contact(new Contact()
                                .name("Equipo MichoMakeup")
                                .email("josesullcapuma01@gmail.com")
                                .url("https://github.com/https-michi"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }

    private String getFormattedDescription() {
        return """
                MichoMakeup es una aplicación web multijugador en tiempo real desarrollada como proyecto académico.

                Características principales:
                - Backend: Spring Boot
                - Frontend: Angular
                - Comunicación en tiempo real: WebSocket
                - Gestión de estado: Redis

                El sistema permite hasta 10 salas de juego activas con 2 a 6 participantes por sala.

                Esta documentación cubre los endpoints REST públicos disponibles para la gestión de salas, usuarios y juego en tiempo real.
                """;
    }
}
