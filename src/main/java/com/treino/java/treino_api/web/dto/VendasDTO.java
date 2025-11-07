package com.treino.java.treino_api.web.dto;

import com.treino.java.treino_api.domain.Cliente;
import com.treino.java.treino_api.domain.Produto;

import java.util.Date;

public record VendasDTO(Integer quantidade, Double precoUnitario, Double total, Date dataCadastro, Long idCliente, Long idProduto) {
}
