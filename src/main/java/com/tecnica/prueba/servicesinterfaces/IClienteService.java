package com.tecnica.prueba.servicesinterfaces;

import com.tecnica.prueba.dtos.ClienteUpdateDTO;
import com.tecnica.prueba.dtos.ClienteRegisterDTO;
import com.tecnica.prueba.dtos.ClienteResponseDTO;

import java.util.List;

public interface IClienteService {
    List<ClienteResponseDTO> listarClientes();
    ClienteResponseDTO detalleCliente(Integer id);
    ClienteResponseDTO crearCliente(ClienteRegisterDTO request);
    ClienteResponseDTO editarCliente(Integer id, ClienteUpdateDTO request);
    void eliminarCliente(Integer id);
}
