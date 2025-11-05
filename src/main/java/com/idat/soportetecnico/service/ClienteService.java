package com.idat.soportetecnico.service;

import com.idat.soportetecnico.model.Cliente;
import java.util.List;

public interface ClienteService {
    Cliente crearCliente(Cliente cliente);
    List<Cliente> obtenerTodosLosClientes();
    Cliente obtenerClientePorId(Long id);
    Cliente actualizarCliente(Long id, Cliente cliente);
    void eliminarCliente(Long id);
    Cliente obtenerClientePorEmail(String email);
    List<Cliente> obtenerClientesPorEmpresa(String empresa);
}