package com.idat.soportetecnico.service;

import com.idat.soportetecnico.model.Tecnico;
import java.util.List;

public interface TecnicoService {
    Tecnico crearTecnico(Tecnico tecnico);
    List<Tecnico> obtenerTodosLosTecnicos();
    Tecnico obtenerTecnicoPorId(Long id);
    Tecnico actualizarTecnico(Long id, Tecnico tecnico);
    void eliminarTecnico(Long id);
    List<Tecnico> obtenerTecnicosPorEspecialidad(String especialidad);
    List<Tecnico> obtenerTecnicosDisponibles();
    Tecnico cambiarDisponibilidad(Long id, Boolean disponible);
}