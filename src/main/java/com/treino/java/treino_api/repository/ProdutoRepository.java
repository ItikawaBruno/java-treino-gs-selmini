package com.treino.java.treino_api.repository;

import com.treino.java.treino_api.domain.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
