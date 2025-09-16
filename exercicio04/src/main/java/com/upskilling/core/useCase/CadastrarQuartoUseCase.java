package com.upskilling.core.useCase;

import com.upskilling.core.model.Quarto;
import com.upskilling.core.repository.QuartoRepository;

public class CadastrarQuartoUseCase {
    private QuartoRepository quartoRepository;

    public CadastrarQuartoUseCase(QuartoRepository quartoRepository) {
        this.quartoRepository = quartoRepository;
    }

    public void executar(int numero, String tipo) {
        quartoRepository.cadastrarQuarto(numero, tipo, Quarto.StatusEnum.DISPONIVEL);
    }
}
