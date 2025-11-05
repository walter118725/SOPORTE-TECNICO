package com.idat.soportetecnico.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@Tag(name = "Health", description = "Endpoints para verificar el estado de la aplicación")
public class HealthController {

    @GetMapping("/health")
    @Operation(summary = "Health Check", description = "Verifica que la API esté funcionando correctamente")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Sistema de Soporte Técnico API está funcionando correctamente");
        response.put("javaVersion", System.getProperty("java.version"));
        response.put("springBootVersion", org.springframework.boot.SpringBootVersion.getVersion());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/info")
    @Operation(summary = "Información de la API", description = "Obtiene información general sobre la aplicación")
    public ResponseEntity<Map<String, String>> info() {
        Map<String, String> response = new HashMap<>();
        response.put("nombre", "Sistema de Soporte Técnico API");
        response.put("version", "1.0.0");
        response.put("descripcion", "API RESTful para gestión de solicitudes de soporte técnico");
        response.put("autor", "IDAT - Desarrollo Backend");
        return ResponseEntity.ok(response);
    }
}
