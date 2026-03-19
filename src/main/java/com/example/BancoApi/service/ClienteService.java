package com.example.BancoApi.service;

import com.example.BancoApi.exception.CaracterFaltante;
import com.example.BancoApi.model.Cliente;
import com.example.BancoApi.repository.ClienteRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class ClienteService {
    //@Autowired iria aqui pero ya no es recomendado porque te obliga a utilizar el objeto
    private final ClienteRepository clienteRepository;
    public ClienteService(ClienteRepository clienteRepository) { this.clienteRepository = clienteRepository; }

    public List<Cliente> getClientes(){ return clienteRepository.getClientes(); }
    public Cliente addCliente(Cliente cliente){
        boolean badEmail = cliente.getEmail().contains("@");
        if(!badEmail){
            log.warn("Email no valido: "+cliente.getEmail());
            throw new CaracterFaltante("El email debe tener @");
        }
        return clienteRepository.addCliente(cliente); }

}
