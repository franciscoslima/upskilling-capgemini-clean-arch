package com.upskilling.core.useCase;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.repository.LancheRepository;

import java.util.List;

public class ListarLanchesDisponiveisUseCase {
    private LancheRepository lancheRepository;

    public ListarLanchesDisponiveisUseCase(LancheRepository lancheRepository) {
        this.lancheRepository = lancheRepository;
    }

    public List<Lanche> executar() {
        List<Lanche> lanchesDisponiveis = lancheRepository.buscarLanchesDisponiveis();
        System.out.println("\n## Lanches Disponíveis ##");
        lanchesDisponiveis.forEach(System.out::println);
        return lanchesDisponiveis;
    }
}
