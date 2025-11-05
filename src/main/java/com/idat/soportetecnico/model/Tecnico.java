package com.idat.soportetecnico.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class Tecnico {
    
    private Long id;
    
    @NotBlank(message = "El nombre del técnico es obligatorio")
    private String nombre;
    
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email debe tener un formato válido")
    private String email;
    
    @NotBlank(message = "La especialidad es obligatoria")
    private String especialidad;
    
    private List<String> tecnologias;
    
    @NotNull(message = "El estado de disponibilidad es obligatorio")
    private Boolean disponible;
    
    // Constructores
    public Tecnico() {
    }
    
    public Tecnico(Long id, String nombre, String email, String especialidad, 
                   List<String> tecnologias, Boolean disponible) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.especialidad = especialidad;
        this.tecnologias = tecnologias;
        this.disponible = disponible;
    }
    
    public Tecnico(String nombre, String email, String especialidad, 
                   List<String> tecnologias, Boolean disponible) {
        this.nombre = nombre;
        this.email = email;
        this.especialidad = especialidad;
        this.tecnologias = tecnologias;
        this.disponible = disponible;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public List<String> getTecnologias() {
        return tecnologias;
    }
    
    public void setTecnologias(List<String> tecnologias) {
        this.tecnologias = tecnologias;
    }
    
    public Boolean getDisponible() {
        return disponible;
    }
    
    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
}