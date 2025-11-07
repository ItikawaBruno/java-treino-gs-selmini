package com.treino.java.treino_api.web.controller;

import com.treino.java.treino_api.domain.Cliente;
import com.treino.java.treino_api.service.ClienteService;
import com.treino.java.treino_api.web.dto.ClienteDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public List<ClienteDTO> listarTodos(){
        return clienteService.listarTodos();
    }

    @GetMapping("/{id}")
    public ClienteDTO listarPorId(@PathVariable Long id){
        return clienteService.listarPorId(id);
    }

    @PostMapping
    public Cliente inserir(@RequestBody ClienteDTO dto){
        return clienteService.inserir(dto);
    }

}
