package com.treino.java.treino_api.service;

import com.treino.java.treino_api.domain.Produto;
import com.treino.java.treino_api.repository.ProdutoRepository;
import com.treino.java.treino_api.web.dto.ProdutoDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository repository;

    public List<ProdutoDTO> listarTodos() {
        List<Produto> produtos = repository.findAll();
        List<ProdutoDTO> produtosDTO = produtos.stream().map(p -> new ProdutoDTO(p.getNome(), p.getPreco(), p.getEstoque())).toList();
        return produtosDTO;
    }

    public ProdutoDTO listarPorid(Long id) {
        Optional<Produto> produto = repository.findById(id);
        if(produto.isEmpty()){
            throw new RuntimeException("Erro ao buscar o produto.");
        }

        Produto p = produto.get();

        return new ProdutoDTO(p.getNome(), p.getPreco(), p.getEstoque());
    }

    public Produto inserir(ProdutoDTO dto) {
        Produto produto = new Produto();
        produto.setNome(dto.nome());
        produto.setPreco(dto.preco());
        produto.setEstoque(dto.estoque());
        return repository.save(produto);
    }
}
