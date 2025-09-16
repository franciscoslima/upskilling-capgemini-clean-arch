package com.upskilling.core.useCase;

import com.upskilling.core.model.Tarefa;
import com.upskilling.core.repository.TarefaRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class CriarTarefaUseCaseTest {

    @Test
    void deveCadastrarTarefaComDescricaoValida() {
        TarefaRepository repoMock = mock(TarefaRepository.class);
        CriarTarefaUseCase useCase = new CriarTarefaUseCase(repoMock);

        useCase.executar("Descrição válida");

        verify(repoMock).cadastrarTarefa(anyInt(), eq("Descrição válida"), eq(Tarefa.StatusEnum.PENDENTE));
    }

    @Test
    void naoDeveCadastrarTarefaComDescricaoVazia() {
        TarefaRepository repoMock = mock(TarefaRepository.class);
        CriarTarefaUseCase useCase = new CriarTarefaUseCase(repoMock);

        assertThrows(RuntimeException.class, () -> useCase.executar(""));
        verify(repoMock, never()).cadastrarTarefa(anyInt(), anyString(), any());
    }

    @Test
    void naoDeveCadastrarTarefaComDescricaoNula() {
        TarefaRepository repoMock = mock(TarefaRepository.class);
        CriarTarefaUseCase useCase = new CriarTarefaUseCase(repoMock);

        assertThrows(RuntimeException.class, () -> useCase.executar(null));
        verify(repoMock, never()).cadastrarTarefa(anyInt(), anyString(), any());
    }
}