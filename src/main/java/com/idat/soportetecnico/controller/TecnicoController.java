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
import com.idat.soportetecnico.model.Tecnico;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/tecnicos")
@Tag(name = "Técnicos", description = "API para gestión de técnicos de soporte")
@Validated
public class TecnicoController {

    private final List<Tecnico> tecnicos = new ArrayList<>();
    private Long nextId = 1L;

    @GetMapping
    @Operation(summary = "Listar todos los técnicos", description = "Obtiene la lista completa de técnicos registrados")
    public ResponseEntity<ApiResponse<List<Tecnico>>> listarTecnicos() {
        ApiResponse<List<Tecnico>> response = ApiResponse.success("Técnicos recuperados exitosamente", tecnicos);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener técnico por ID", description = "Obtiene los detalles de un técnico específico")
    public ResponseEntity<ApiResponse<Tecnico>> obtenerTecnicoPorId(@PathVariable Long id) {
        Tecnico tecnico = tecnicos.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (tecnico == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Técnico no encontrado con ID: " + id));
        }
        
        return ResponseEntity.ok(ApiResponse.success("Técnico encontrado", tecnico));
    }

    @GetMapping("/disponibles")
    @Operation(summary = "Listar técnicos disponibles", description = "Obtiene la lista de técnicos que están disponibles")
    public ResponseEntity<ApiResponse<List<Tecnico>>> listarTecnicosDisponibles() {
        List<Tecnico> disponibles = tecnicos.stream()
                .filter(Tecnico::getDisponible)
                .collect(Collectors.toList());
        
        return ResponseEntity.ok(ApiResponse.success("Técnicos disponibles recuperados", disponibles));
    }

    @PostMapping
    @Operation(summary = "Crear nuevo técnico", description = "Registra un nuevo técnico en el sistema")
    public ResponseEntity<ApiResponse<Tecnico>> crearTecnico(@Valid @RequestBody Tecnico tecnico) {
        tecnico.setId(nextId++);
        if (tecnico.getDisponible() == null) {
            tecnico.setDisponible(true);
        }
        tecnicos.add(tecnico);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Técnico creado exitosamente", tecnico));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar técnico", description = "Actualiza los datos de un técnico existente")
    public ResponseEntity<ApiResponse<Tecnico>> actualizarTecnico(
            @PathVariable Long id,
            @Valid @RequestBody Tecnico tecnicoActualizado) {
        
        Tecnico tecnico = tecnicos.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (tecnico == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Técnico no encontrado con ID: " + id));
        }
        
        tecnico.setNombre(tecnicoActualizado.getNombre());
        tecnico.setEmail(tecnicoActualizado.getEmail());
        tecnico.setEspecialidad(tecnicoActualizado.getEspecialidad());
        tecnico.setTecnologias(tecnicoActualizado.getTecnologias());
        tecnico.setDisponible(tecnicoActualizado.getDisponible());
        
        return ResponseEntity.ok(ApiResponse.success("Técnico actualizado exitosamente", tecnico));
    }

    @PatchMapping("/{id}/disponibilidad")
    @Operation(summary = "Cambiar disponibilidad", description = "Cambia el estado de disponibilidad de un técnico")
    public ResponseEntity<ApiResponse<Tecnico>> cambiarDisponibilidad(
            @PathVariable Long id,
            @RequestParam Boolean disponible) {
        
        Tecnico tecnico = tecnicos.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst()
                .orElse(null);
        
        if (tecnico == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Técnico no encontrado con ID: " + id));
        }
        
        tecnico.setDisponible(disponible);
        return ResponseEntity.ok(ApiResponse.success("Disponibilidad actualizada", tecnico));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar técnico", description = "Elimina un técnico del sistema")
    public ResponseEntity<ApiResponse<Void>> eliminarTecnico(@PathVariable Long id) {
        boolean eliminado = tecnicos.removeIf(t -> t.getId().equals(id));
        
        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Técnico no encontrado con ID: " + id));
        }
        
        return ResponseEntity.ok(ApiResponse.success("Técnico eliminado exitosamente"));
    }
}
