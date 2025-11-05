package com.idat.soportetecnico.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public class Solicitud {
    
    private Long id;
    
    @NotBlank(message = "El título es obligatorio")
    @Size(min = 5, max = 100, message = "El título debe tener entre 5 y 100 caracteres")
    private String titulo;
    
    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 10, max = 1000, message = "La descripción debe tener entre 10 y 1000 caracteres")
    private String descripcion;
    
    @NotNull(message = "El cliente es obligatorio")
    private Cliente cliente;
    
    private Tecnico tecnicoAsignado;
    
    @NotNull(message = "El estado es obligatorio")
    private EstadoSolicitud estado;
    
    @NotNull(message = "La prioridad es obligatoria")
    private PrioridadSolicitud prioridad;
    
    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;
    
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private LocalDateTime fechaResolucion;
    private String notasResolucion;
    
    // Constructores
    public Solicitud() {
    }
    
    public Solicitud(Long id, String titulo, String descripcion, Cliente cliente,
                     Tecnico tecnicoAsignado, EstadoSolicitud estado, PrioridadSolicitud prioridad,
                     String categoria, LocalDateTime fechaCreacion, LocalDateTime fechaActualizacion,
                     LocalDateTime fechaResolucion, String notasResolucion) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.cliente = cliente;
        this.tecnicoAsignado = tecnicoAsignado;
        this.estado = estado;
        this.prioridad = prioridad;
        this.categoria = categoria;
        this.fechaCreacion = fechaCreacion;
        this.fechaActualizacion = fechaActualizacion;
        this.fechaResolucion = fechaResolucion;
        this.notasResolucion = notasResolucion;
    }
    
    public Solicitud(String titulo, String descripcion, Cliente cliente, 
                     PrioridadSolicitud prioridad, String categoria) {
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.cliente = cliente;
        this.prioridad = prioridad;
        this.categoria = categoria;
        this.estado = EstadoSolicitud.PENDIENTE;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    // Métodos de negocio
    public void asignarTecnico(Tecnico tecnico) {
        this.tecnicoAsignado = tecnico;
        this.estado = EstadoSolicitud.EN_PROCESO;
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public void resolver(String notas) {
        this.estado = EstadoSolicitud.RESUELTA;
        this.notasResolucion = notas;
        this.fechaResolucion = LocalDateTime.now();
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    public void actualizarFecha() {
        this.fechaActualizacion = LocalDateTime.now();
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    public Tecnico getTecnicoAsignado() {
        return tecnicoAsignado;
    }
    
    public void setTecnicoAsignado(Tecnico tecnicoAsignado) {
        this.tecnicoAsignado = tecnicoAsignado;
    }
    
    public EstadoSolicitud getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoSolicitud estado) {
        this.estado = estado;
    }
    
    public PrioridadSolicitud getPrioridad() {
        return prioridad;
    }
    
    public void setPrioridad(PrioridadSolicitud prioridad) {
        this.prioridad = prioridad;
    }
    
    public String getCategoria() {
        return categoria;
    }
    
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }
    
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
    
    public LocalDateTime getFechaResolucion() {
        return fechaResolucion;
    }
    
    public void setFechaResolucion(LocalDateTime fechaResolucion) {
        this.fechaResolucion = fechaResolucion;
    }
    
    public String getNotasResolucion() {
        return notasResolucion;
    }
    
    public void setNotasResolucion(String notasResolucion) {
        this.notasResolucion = notasResolucion;
    }
}