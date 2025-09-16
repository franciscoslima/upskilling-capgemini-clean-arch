package com.upskilling.core.useCase;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.repository.LancheRepository;

public class CadastrarLancheUseCase {
    private LancheRepository lancheRepository;

    public CadastrarLancheUseCase(LancheRepository lancheRepository) {
        this.lancheRepository = lancheRepository;
    }

    public Lanche executar(String nome, double preco, boolean disponibilidade) {
        Lanche lanche = lancheRepository.cadastrarLanche(nome, preco, disponibilidade);
        System.out.println("Lanche Cadastrado: " + nome + " | Preço: " + preco + " | Disponível: " + disponibilidade);

        return lanche;
    }
}
