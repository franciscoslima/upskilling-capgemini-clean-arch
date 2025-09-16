package com.upskilling.core.useCase;

import com.upskilling.core.model.Quarto;
import com.upskilling.core.repository.QuartoRepository;

import java.util.List;

public class ListarQuartosUseCase {
    private QuartoRepository quartoRepository;

    public ListarQuartosUseCase(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public void executar() {
        List<Quarto> quartos = quartoRepository.buscarQuartos();
        System.out.println("## Lista de Quartos ##");
        quartos.forEach(System.out::println);
    }
}
