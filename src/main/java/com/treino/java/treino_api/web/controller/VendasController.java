package com.treino.java.treino_api.web.controller;

import com.treino.java.treino_api.domain.Vendas;
import com.treino.java.treino_api.service.VendasService;
import com.treino.java.treino_api.web.dto.VendasDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vendas")
public class VendasController {

    @Autowired
    private VendasService service;

    @PostMapping
    public Vendas inserir(@RequestBody VendasDTO dto){
        return service.inserir(dto);
    }

}
