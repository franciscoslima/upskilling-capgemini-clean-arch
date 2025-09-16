package com.upskilling.core.useCase;

import com.upskilling.core.model.Filme;
import com.upskilling.core.repository.FilmeRepository;

public class BuscarFilmePorTituloUseCase {
    private FilmeRepository filmeRepository;

    public BuscarFilmePorTituloUseCase(FilmeRepository filmeRepository) {
        this.filmeRepository = filmeRepository;
    }

    public Filme execute(String titulo) {
        Filme filme = filmeRepository.buscarFilmePorTitulo(titulo);
        System.out.println(String.format("""
                ## Filme Encontrado ##
                Titulo: %s
                Gênero: %s
                Ano: %s
                """, filme.getTitulo(), filme.getGenero(), filme.getAno()));

        return filme;
    }
}
