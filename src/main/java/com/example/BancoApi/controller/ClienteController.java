package com.example.BancoApi.controller;

import com.example.BancoApi.model.Cliente;
import com.example.BancoApi.service.ClienteService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@Slf4j
public class ClienteController {
    private final ClienteService clienteService;
    public ClienteController(ClienteService clienteService) { this.clienteService = clienteService; }

    @GetMapping
    public ResponseEntity<List<Cliente>> getClientes(){
        return ResponseEntity.ok(clienteService.getClientes());
    }
    @PostMapping
    public ResponseEntity<Cliente> createCliente(@RequestBody Cliente cliente){
        log.info("Guardando cliente nuevo con nombre: ", cliente.getNombre());
        clienteService.addCliente(cliente);
        return new ResponseEntity<Cliente>(cliente, HttpStatus.CREATED);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCliente(@RequestParam Long id, @RequestBody Cliente cliente){
        return ResponseEntity.ok("Se borró un cliente exitosamente.");
    }
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCliente(@RequestParam Long id, @RequestBody Cliente cliente){
        return ResponseEntity.ok("Se actualizó un cliente exitosamente.");
    }

}


