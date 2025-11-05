package com.idat.soportetecnico.model;

public enum EstadoSolicitud {
    PENDIENTE("Pendiente de asignación"),
    EN_PROCESO("En proceso de atención"),
    RESUELTA("Resuelta"),
    CANCELADA("Cancelada"),
    EN_ESPERA("En espera de información");
    
    private final String descripcion;
    
    EstadoSolicitud(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
}
