package com.treino.java.treino_api.service;

import com.treino.java.treino_api.domain.Cliente;
import com.treino.java.treino_api.domain.Produto;
import com.treino.java.treino_api.domain.Vendas;
import com.treino.java.treino_api.repository.ClienteRepository;
import com.treino.java.treino_api.repository.ProdutoRepository;
import com.treino.java.treino_api.repository.VendasRepository;
import com.treino.java.treino_api.web.dto.VendasDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VendasService {

    @Autowired
    private VendasRepository vendasRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    public Vendas inserir(VendasDTO dto) {
        Produto produto = produtoRepository.findById(dto.idProduto()).orElseThrow(() -> new RuntimeException("Erro ao encontrar produto"));
        Cliente cliente =  clienteRepository.findById(dto.idCliente()).orElseThrow(() -> new RuntimeException("Erro ao encontrar cliente"));
        Vendas vendas = new Vendas();
        vendas.setProduto(produto);
        vendas.setCliente(cliente);
        vendas.setTotal(dto.total());
        vendas.setDataCadastro(dto.dataCadastro());
        vendas.setPrecoUnitario(dto.precoUnitario());
        vendas.setQuantidade(dto.quantidade());
        return vendasRepository.save(vendas);
    }
}
