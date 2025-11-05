package com.idat.soportetecnico.model;

public enum PrioridadSolicitud {
    BAJA("Baja", 1),
    MEDIA("Media", 2),
    ALTA("Alta", 3),
    CRITICA("Crítica", 4);
    
    private final String descripcion;
    private final int nivel;
    
    PrioridadSolicitud(String descripcion, int nivel) {
        this.descripcion = descripcion;
        this.nivel = nivel;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public int getNivel() {
        return nivel;
    }
}