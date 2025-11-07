package com.treino.java.treino_api.web.controller;

import com.treino.java.treino_api.domain.Produto;
import com.treino.java.treino_api.service.ProdutoService;
import com.treino.java.treino_api.web.dto.ProdutoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService service;

    @GetMapping
    public List<ProdutoDTO> listarTodos(){
        return service.listarTodos();
    }

    @GetMapping("/{id}")
    public ProdutoDTO listarPorId(@PathVariable Long id){
        return service.listarPorid(id);
    }

    @PostMapping
    public Produto inserir(@RequestBody ProdutoDTO dto){
        return service.inserir(dto);
    }

}
