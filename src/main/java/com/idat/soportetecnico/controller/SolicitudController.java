package com.idat.soportetecnico.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.idat.soportetecnico.dto.ApiResponse;
import com.idat.soportetecnico.model.EstadoSolicitud;
import com.idat.soportetecnico.model.Solicitud;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/solicitudes")
@Tag(name = "Solicitudes", description = "API para gestión de solicitudes de soporte técnico")
@Validated
public class SolicitudController {

    private final List<Solicitud> solicitudes = new ArrayList<>();
    private Long nextId = 1L;

    @GetMapping
    @Operation(summary = "Listar todas las solicitudes", description = "Obtiene la lista completa de solicitudes")
    public ResponseEntity<ApiResponse<List<Solicitud>>> listarSolicitudes(
            @RequestParam(required = false) EstadoSolicitud estado) {
        
        List<Solicitud> resultado = solicitudes;
        
        if (estado != null) {
            resultado = solicitudes.stream()
                    .filter(s -> s.getEstado().equals(estado))
                    .collect(Collectors.toList());
        }
        
        ApiResponse<List<Solicitud>> response = ApiResponse.success("Solicitudes recuperadas exitosamente", resultado);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener solicitud por ID", description = "Obtiene los detalles de una solicitud específica")
    public ResponseEntity<ApiResponse<Solicitud>> obtenerSolicitudPorId(@PathVariable Long id) {
        Solicitud solicitud = solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (solicitud == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Solicitud no encontrada con ID: " + id));
        }
        
        return ResponseEntity.ok(ApiResponse.success("Solicitud encontrada", solicitud));
    }

    @GetMapping("/pendientes")
    @Operation(summary = "Listar solicitudes pendientes", description = "Obtiene todas las solicitudes en estado pendiente")
    public ResponseEntity<ApiResponse<List<Solicitud>>> listarSolicitudesPendientes() {
        List<Solicitud> pendientes = solicitudes.stream()
                .filter(s -> s.getEstado().equals(EstadoSolicitud.PENDIENTE))
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Solicitudes pendientes", pendientes));
    }

    @PostMapping
    @Operation(summary = "Crear nueva solicitud", description = "Registra una nueva solicitud de soporte")
    public ResponseEntity<ApiResponse<Solicitud>> crearSolicitud(@Valid @RequestBody Solicitud solicitud) {
        solicitud.setId(nextId++);
        solicitudes.add(solicitud);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Solicitud creada exitosamente", solicitud));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar solicitud", description = "Actualiza los datos de una solicitud existente")
    public ResponseEntity<ApiResponse<Solicitud>> actualizarSolicitud(
            @PathVariable Long id,
            @Valid @RequestBody Solicitud solicitudActualizada) {
        
        Solicitud solicitud = solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (solicitud == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Solicitud no encontrada con ID: " + id));
        }
        
        solicitud.setTitulo(solicitudActualizada.getTitulo());
        solicitud.setDescripcion(solicitudActualizada.getDescripcion());
        solicitud.setPrioridad(solicitudActualizada.getPrioridad());
        solicitud.setCategoria(solicitudActualizada.getCategoria());
        solicitud.actualizarFecha();
        
        return ResponseEntity.ok(ApiResponse.success("Solicitud actualizada exitosamente", solicitud));
    }

    @PatchMapping("/{id}/resolver")
    @Operation(summary = "Resolver solicitud", description = "Marca una solicitud como resuelta")
    public ResponseEntity<ApiResponse<Solicitud>> resolverSolicitud(
            @PathVariable Long id,
            @RequestParam String notas) {
        
        Solicitud solicitud = solicitudes.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (solicitud == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Solicitud no encontrada con ID: " + id));
        }
        
        solicitud.resolver(notas);
        return ResponseEntity.ok(ApiResponse.success("Solicitud resuelta exitosamente", solicitud));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar solicitud", description = "Elimina una solicitud del sistema")
    public ResponseEntity<ApiResponse<Void>> eliminarSolicitud(@PathVariable Long id) {
        boolean eliminado = solicitudes.removeIf(s -> s.getId().equals(id));
        
        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Solicitud no encontrada con ID: " + id));
        }
        
        return ResponseEntity.ok(ApiResponse.success("Solicitud eliminada exitosamente"));
    }
}
