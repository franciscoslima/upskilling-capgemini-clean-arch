package com.upskilling.core.repository;

import com.upskilling.core.model.Lanche;

import java.util.List;

public interface LancheRepository {
    Lanche cadastrarLanche(String nome, double preco, boolean disponibilidade);
    List<Lanche> buscarLanchesDisponiveis();
}
