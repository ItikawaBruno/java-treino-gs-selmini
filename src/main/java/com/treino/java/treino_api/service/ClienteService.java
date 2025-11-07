package com.treino.java.treino_api.service;

import com.treino.java.treino_api.domain.Cliente;
import com.treino.java.treino_api.repository.ClienteRepository;
import com.treino.java.treino_api.web.dto.ClienteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<ClienteDTO> listarTodos() {
        List<Cliente> clientes = clienteRepository.findAll();
        List<ClienteDTO> clienteDTOS = clientes.stream().map(c -> new ClienteDTO(c.getNome(), c.getEmail(), c.getTelefone())).toList();
        return clienteDTOS;
    }

    public ClienteDTO listarPorId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        if(cliente.isEmpty()){
            throw new RuntimeException("Erro ao encontrar o cliente");
        }
        var c = cliente.get();
        return new ClienteDTO(c.getNome(), c.getEmail(), c.getTelefone());
    }

    public Cliente inserir(ClienteDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setEmail(dto.email());
        cliente.setTelefone(dto.telefone());
        return clienteRepository.save(cliente);
    }
}
