package com.tecnica.prueba.controllers;

import com.tecnica.prueba.dtos.ClienteRegisterDTO;
import com.tecnica.prueba.dtos.ClienteResponseDTO;
import com.tecnica.prueba.dtos.ClienteUpdateDTO;
import com.tecnica.prueba.servicesinterfaces.IClienteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/clientes")
@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class ClienteController {
    final IClienteService clienteService;

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> listarClientes() {
        return ResponseEntity.ok(clienteService.listarClientes());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> detalleCliente(@PathVariable Integer id) {
        return ResponseEntity.status(HttpStatus.FOUND)
                .body(clienteService.detalleCliente(id));
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> crearCliente(@Valid @RequestBody ClienteRegisterDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clienteService.crearCliente(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> editarCliente(@Valid @RequestBody ClienteUpdateDTO request, @PathVariable Integer id) {
        return ResponseEntity.ok(clienteService.editarCliente(id,request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarCliente(@PathVariable Integer id) {
        clienteService.eliminarCliente(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body("Cliente con id " + id + " eliminado exitosamente...");
    }
}
