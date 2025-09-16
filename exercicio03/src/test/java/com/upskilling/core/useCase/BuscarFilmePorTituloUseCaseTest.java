package com.upskilling.core.useCase;

import com.upskilling.core.model.Filme;
import com.upskilling.core.repository.FilmeRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.Mockito.verify;

class BuscarFilmePorTituloUseCaseTest {

    @Test
    void deveRetornarFilmeQuandoTituloExiste() {
        FilmeRepository repoMock = mock(FilmeRepository.class);

        Filme filmeEsperado = new Filme("Interestelar", "Ficção Científica", 2014);
        when(repoMock.buscarFilmePorTitulo("Interestelar")).thenReturn(filmeEsperado);

        BuscarFilmePorTituloUseCase useCase = new BuscarFilmePorTituloUseCase(repoMock);

        Filme filme = useCase.execute("Interestelar");

        assertNotNull(filme);
        assertEquals("Interestelar", filme.getTitulo());
        assertEquals("Ficção Científica", filme.getGenero());
        assertEquals(2014, filme.getAno());
        verify(repoMock).buscarFilmePorTitulo("Interestelar");
    }
}