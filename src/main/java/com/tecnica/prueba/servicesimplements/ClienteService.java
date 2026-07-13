package com.tecnica.prueba.servicesimplements;

import com.tecnica.prueba.dtos.ClienteUpdateDTO;
import com.tecnica.prueba.dtos.ClienteRegisterDTO;
import com.tecnica.prueba.dtos.ClienteResponseDTO;
import com.tecnica.prueba.entities.Cliente;
import com.tecnica.prueba.repositories.IClienteRepository;
import com.tecnica.prueba.servicesinterfaces.IClienteService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClienteService implements IClienteService {
    final IClienteRepository clienteRepository;
    final ModelMapper modelMapper;

    @Override
    public List<ClienteResponseDTO> listarClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(cliente -> modelMapper.map(cliente, ClienteResponseDTO.class))
                .toList();
    }

    @Override
    public ClienteResponseDTO detalleCliente(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));
        return modelMapper.map(cliente, ClienteResponseDTO.class);
    }

    @Override
    @Transactional
    public ClienteResponseDTO crearCliente(ClienteRegisterDTO request) {
        //primero vamos a verificar que el correo no se encuentre ya registrado
        Optional<Cliente> clienteOptional = clienteRepository.findByCorreo(request.getCorreo());
        if (clienteOptional.isPresent())
            throw new ResponseStatusException(HttpStatus.CONFLICT,"Ya se encuentra registrado dicho correo");
        Cliente cliente = modelMapper.map(request, Cliente.class);
        cliente.setEstado(true);
        return modelMapper.map(clienteRepository.save(cliente), ClienteResponseDTO.class);
    }

    @Override
    @Transactional
    public ClienteResponseDTO editarCliente(Integer id, ClienteUpdateDTO request) {
        // Buscamos al cliente
        Cliente clienteRegistrado = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no registrado"));
        modelMapper.map(request, clienteRegistrado);
        return modelMapper.map(clienteRepository.save(clienteRegistrado), ClienteResponseDTO.class);
    }

    @Override
    @Transactional
    public void eliminarCliente(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente a eliminar no registrado"));
        clienteRepository.delete(cliente);
    }
}
