package com.upskilling.core.useCase;

import com.upskilling.core.model.Quarto;
import com.upskilling.core.repository.QuartoRepository;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.*;

class ListarQuartosUseCaseTest {

    @Test
    void deveListarQuartosQuandoExistemQuartos() {
        QuartoRepository repoMock = mock(QuartoRepository.class);
        List<Quarto> quartos = Arrays.asList(
                new Quarto(1, "Suíte Master", Quarto.StatusEnum.DISPONIVEL),
                new Quarto(2, "Suíte Standard", Quarto.StatusEnum.OCUPADO)
        );
        when(repoMock.buscarQuartos()).thenReturn(quartos);

        ListarQuartosUseCase useCase = new ListarQuartosUseCase(repoMock);

        useCase.executar();

        verify(repoMock).buscarQuartos();
    }
}