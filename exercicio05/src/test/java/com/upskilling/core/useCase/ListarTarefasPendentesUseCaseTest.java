package com.upskilling.core.useCase;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.repository.TarefaRepository;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;

class ListarTarefasPendentesUseCaseTest {

    @Test
    void deveListarTarefasPendentesQuandoExistiremTarefas() {
        TarefaRepository repoMock = mock(TarefaRepository.class);
        List<Tarefa> tarefasPendentes = Arrays.asList(
                new Tarefa("Tarefa 1"),
                new Tarefa("Tarefa 2")
        );
        when(repoMock.buscarTarefasPendentes()).thenReturn(tarefasPendentes);

        ListarTarefasPendentesUseCase useCase = new ListarTarefasPendentesUseCase(repoMock);

        useCase.executar();

        verify(repoMock).buscarTarefasPendentes();
    }

    @Test
    void deveListarTarefasPendentesVazioQuandoNaoExistiremTarefas() {
        TarefaRepository repoMock = mock(TarefaRepository.class);
        when(repoMock.buscarTarefasPendentes()).thenReturn(Collections.emptyList());
        ListarTarefasPendentesUseCase useCase = new ListarTarefasPendentesUseCase(repoMock);

        useCase.executar();
        verify(repoMock).buscarTarefasPendentes();
    }
}