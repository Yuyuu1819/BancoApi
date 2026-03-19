package com.example.BancoApi.repository;

import com.example.BancoApi.model.Cliente;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ClienteRepository {
    private static Long idRef = 0L;
    private List<Cliente> clientes = new ArrayList<>();

    public List<Cliente> getClientes(){ return clientes; }
    public Cliente addCliente(Cliente cliente){
        cliente.setId(idRef++);
        clientes.add(cliente); return cliente;
    }
}
