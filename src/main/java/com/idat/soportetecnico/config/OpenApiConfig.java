package com.idat.soportetecnico.config;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Sistema de Soporte Técnico API")
                        .version("1.0.0")
                        .description("API RESTful para gestión de solicitudes de soporte técnico. " +
                                "Permite administrar clientes, técnicos y solicitudes de soporte de manera eficiente.")
                        .contact(new Contact()
                                .name("IDAT - Desarrollo Backend")
                                .email("soporte@idat.edu.pe")
                                .url("https://www.idat.edu.pe"))
                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Servidor de Desarrollo")
                ));
    }
}
