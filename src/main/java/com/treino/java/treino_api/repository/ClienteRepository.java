package com.treino.java.treino_api.repository;

import com.treino.java.treino_api.domain.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
