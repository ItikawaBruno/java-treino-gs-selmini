package com.treino.java.treino_api.repository;

import com.treino.java.treino_api.domain.Vendas;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendasRepository extends JpaRepository<Vendas, Long> {
}
