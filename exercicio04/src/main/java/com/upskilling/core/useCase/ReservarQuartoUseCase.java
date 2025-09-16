package com.upskilling.core.useCase;

import com.upskilling.core.repository.QuartoRepository;

public class ReservarQuartoUseCase {
    private QuartoRepository quartoRepository;

    public ReservarQuartoUseCase(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public void executar(int numeroDoQuarto) {
        quartoRepository.reservarQuarto(numeroDoQuarto);
    }
}
