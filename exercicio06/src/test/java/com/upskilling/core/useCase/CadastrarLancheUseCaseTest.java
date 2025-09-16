package com.upskilling.core.useCase;

import com.upskilling.core.model.Lanche;
import com.upskilling.core.repository.LancheRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CadastrarLancheUseCaseTest {

    private static LancheRepository repoMock;

    @BeforeAll
    static void setupAll() {
        repoMock = mock(LancheRepository.class);
    }

    @Test
    void deveCadastrarLancheComDadosValidos() {
        Lanche lancheEsperado = new Lanche("X-Burger", 15.0, true);
        when(repoMock.cadastrarLanche("X-Burger", 15.0, true)).thenReturn(lancheEsperado);

        CadastrarLancheUseCase useCase = new CadastrarLancheUseCase(repoMock);

        Lanche lanche = useCase.executar("X-Burger", 15.0, true);

        assertNotNull(lanche);
        assertEquals("X-Burger", lanche.getNome());
        assertEquals(15.0, lanche.getPreco());
        assertTrue(lanche.isDispobilidade());
        verify(repoMock).cadastrarLanche("X-Burger", 15.0, true);
    }

    @Test
    void deveCadastrarLancheIndisponivel() {
        Lanche lancheEsperado = new Lanche("X-Salada", 12.0, false);
        when(repoMock.cadastrarLanche("X-Salada", 12.0, false)).thenReturn(lancheEsperado);

        CadastrarLancheUseCase useCase = new CadastrarLancheUseCase(repoMock);

        Lanche lanche = useCase.executar("X-Salada", 12.0, false);

        assertNotNull(lanche);
        assertEquals("X-Salada", lanche.getNome());
        assertEquals(12.0, lanche.getPreco());
        assertFalse(lanche.isDispobilidade());
        verify(repoMock).cadastrarLanche("X-Salada", 12.0, false);
    }
}