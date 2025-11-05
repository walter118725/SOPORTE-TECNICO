package com.idat.soportetecnico.service;

import com.idat.soportetecnico.model.EstadoSolicitud;
import com.idat.soportetecnico.model.PrioridadSolicitud;
import com.idat.soportetecnico.model.Solicitud;
import java.util.List;

public interface SolicitudService {
    Solicitud crearSolicitud(Solicitud solicitud);
    List<Solicitud> obtenerTodasLasSolicitudes();
    Solicitud obtenerSolicitudPorId(Long id);
    Solicitud actualizarSolicitud(Long id, Solicitud solicitud);
    void eliminarSolicitud(Long id);
    Solicitud asignarTecnico(Long solicitudId, Long tecnicoId);
    Solicitud cambiarEstado(Long id, EstadoSolicitud nuevoEstado);
    List<Solicitud> obtenerSolicitudesPorEstado(EstadoSolicitud estado);
    List<Solicitud> obtenerSolicitudesPorPrioridad(PrioridadSolicitud prioridad);
    List<Solicitud> obtenerSolicitudesPorTecnico(Long tecnicoId);
    Solicitud resolverSolicitud(Long id, String notasResolucion);
}